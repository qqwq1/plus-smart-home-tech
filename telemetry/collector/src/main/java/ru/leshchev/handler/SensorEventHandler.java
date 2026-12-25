package ru.leshchev.handler;

import org.springframework.stereotype.Service;
import ru.leshchev.dto.sensor.SensorEventDto;
import ru.leshchev.mapper.sensor.SensorEventMapper;
import ru.leshchev.service.EventProducer;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class SensorEventHandler {
    private final Map<Class<? extends SensorEventDto>, SensorEventMapper<?>> mappers;
    private final EventProducer eventProducer;


    public SensorEventHandler(List<SensorEventMapper<?>> mappersList, EventProducer eventProducer) {
        this.mappers = mappersList.stream()
                .collect(Collectors.toMap(
                        SensorEventMapper::getSupportedType,
                        Function.identity()
                ));
        this.eventProducer = eventProducer;
    }

    public void handle(SensorEventDto event) {
        var mapper = mappers.get(event.getClass());
        if (mapper == null) {
            throw new IllegalArgumentException("Не найден маппер для " + event.getType());
        }

        SensorEventAvro sensorEventAvro = SensorEventAvro.newBuilder()
                .setId(event.getId())
                .setHubId(event.getHubId())
                .setTimestamp(event.getTimestamp())
                .setPayload(mapper.map(event))
                .build();

        eventProducer.sendSensorEvent(sensorEventAvro);
    }
}
