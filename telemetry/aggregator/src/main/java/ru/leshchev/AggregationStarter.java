package ru.leshchev;

import jakarta.annotation.PreDestroy;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.KafkaException;
import org.apache.kafka.common.errors.WakeupException;
import org.springframework.stereotype.Component;
import ru.leshchev.config.KafkaProperties;
import ru.leshchev.service.SnapshotService;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.SensorsSnapshotAvro;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@Slf4j
@Component
@RequiredArgsConstructor
public class AggregationStarter {

    private final Consumer<String, SensorEventAvro> consumer;
    private final Producer<String, SensorsSnapshotAvro> producer;
    private final KafkaProperties kafkaProperties;
    private final SnapshotService snapshotService;

    private final CountDownLatch stopped = new CountDownLatch(1);
    private volatile boolean running;

    public void start() {
        boolean commitPending = false;
        running = true;
        try {
            consumer.subscribe(List.of(kafkaProperties.topics().sensors()));
            while (running) {
                ConsumerRecords<String, SensorEventAvro> records = consumer
                        .poll(kafkaProperties.consumer().pollTimeout());
                if (records.isEmpty()) {
                    continue;
                }

                processBatch(records);
                commitPending = true;
                consumer.commitSync();
                commitPending = false;
            }
        } catch (WakeupException e) {
            if (running) {
                throw e;
            }
            if (commitPending) {
                consumer.commitSync();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new KafkaException("Прервано ожидание подтверждения отправки снимков", e);
        } catch (ExecutionException e) {
            throw new KafkaException("Не удалось отправить снимок в " + kafkaProperties.topics().snapshots(),
                    e.getCause());
        } finally {
            running = false;
            stopped.countDown();
        }
    }

    private void processBatch(ConsumerRecords<String, SensorEventAvro> records)
            throws InterruptedException, ExecutionException {
        List<Future<RecordMetadata>> sends = new ArrayList<>();
        for (ConsumerRecord<String, SensorEventAvro> record : records) {
            snapshotService.updateState(record.value()).map(this::send).ifPresent(sends::add);
        }

        for (Future<RecordMetadata> send : sends) {
            RecordMetadata metadata = send.get();
            log.debug("Снимок отправлен в топик {}, партиция {}, offset {}",
                    metadata.topic(), metadata.partition(), metadata.offset());
        }
    }

    private Future<RecordMetadata> send(SensorsSnapshotAvro snapshot) {
        var record = new ProducerRecord<String, SensorsSnapshotAvro>(
                kafkaProperties.topics().snapshots(),
                null,
                snapshot.getTimestamp().toEpochMilli(),
                snapshot.getHubId(),
                snapshot
        );
        return producer.send(record);
    }

    @PreDestroy
    public void stop() throws InterruptedException {
        if (running) {
            running = false;
            consumer.wakeup();
            stopped.await();
        }
    }
}
