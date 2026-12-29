package ru.leshchev.handler;

import org.springframework.stereotype.Service;
import ru.leshchev.dto.sensor.SensorEventDto;
import ru.leshchev.mapper.sensor.dto.SensorEventDtoMapper;
import ru.leshchev.mapper.sensor.proto.SensorEventProtoMapper;
import ru.leshchev.service.EventProducer;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;
import ru.yandex.practicum.kafka.telemetry.event.SensorEventAvro;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class SensorEventHandler {
    private final Map<Class<? extends SensorEventDto>, SensorEventDtoMapper<?>> dtoMappers;
    private final Map<SensorEventProto.PayloadCase, SensorEventProtoMapper> protoMappers;
    private final EventProducer eventProducer;


    public SensorEventHandler(
            List<SensorEventDtoMapper<?>> dtoMappersList,
            List<SensorEventProtoMapper> protoMappersList,
            EventProducer eventProducer

    ) {
        this.dtoMappers = dtoMappersList.stream()
                .collect(Collectors.toMap(
                        SensorEventDtoMapper::getSupportedType,
                        Function.identity()
                ));

        this.protoMappers = protoMappersList.stream()
                .collect(Collectors.toMap(
                        SensorEventProtoMapper::getSupportedPayloadCase,
                        Function.identity()
                ));

        this.eventProducer = eventProducer;
    }

    public void handle(SensorEventDto event) {
        var mapper = dtoMappers.get(event.getClass());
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

    public void handle(SensorEventProto event) {
        var mapper = protoMappers.get(event.getPayloadCase());
        if (mapper == null) {
            throw new IllegalArgumentException("Не найден маппер для " + event.getPayloadCase());
        }

        SensorEventAvro sensorEventAvro = SensorEventAvro.newBuilder()
                .setId(event.getId())
                .setHubId(event.getHubId())
                .setTimestamp(Instant.ofEpochSecond(
                        event.getTimestamp().getSeconds(),
                        event.getTimestamp().getNanos()
                ))
                .setPayload(mapper.mapPayload(event))
                .build();

        eventProducer.sendSensorEvent(sensorEventAvro);
    }
}
