package ru.leshchev.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.avro.specific.SpecificRecord;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

@Service
@Slf4j
public class EventProducer {
    private final Producer<String, SpecificRecord> producer;
    private final String sensorsTopic;
    private final String hubsTopic;

    public EventProducer(Producer<String, SpecificRecord> producer,
                         @Value("${kafka.topics.sensors}") String sensorsTopic,
                         @Value("${kafka.topics.hubs}") String hubsTopic) {
        this.producer = producer;
        this.sensorsTopic = sensorsTopic;
        this.hubsTopic = hubsTopic;
    }

    public void sendSensorEvent(SensorEventAvro event) {
        var record = new ProducerRecord<String, SpecificRecord>(
                sensorsTopic,
                null,
                event.getTimestamp().toEpochMilli(),
                event.getHubId(),
                event
        );

        producer.send(record, (metadata, exception) -> {
            if (exception != null) {
                log.error("Ошибка отправки события датчика {} в топик {}",
                        event.getId(), sensorsTopic, exception);
            }
        });
    }

    public void sendHubEvent(HubEventAvro event) {
        var record = new ProducerRecord<String, SpecificRecord>(
                hubsTopic,
                null,
                event.getTimestamp().toEpochMilli(),
                event.getHubId(),
                event
        );

        producer.send(record, (metadata, exception) -> {
            if (exception != null) {
                log.error("Ошибка отправки события хаба {} в топик {}",
                        event.getHubId(), hubsTopic, exception);
            }
        });
    }
}
