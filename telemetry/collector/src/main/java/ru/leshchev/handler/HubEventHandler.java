package ru.leshchev.handler;

import org.springframework.stereotype.Service;
import ru.leshchev.dto.hub.HubEventDto;
import ru.leshchev.mapper.hub.dto.HubEventDtoMapper;
import ru.leshchev.mapper.hub.proto.HubEventProtoMapper;
import ru.leshchev.service.EventProducer;
import ru.yandex.practicum.grpc.telemetry.event.HubEventProto;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class HubEventHandler {
    private final Map<Class<? extends HubEventDto>, HubEventDtoMapper<?>> dtoMappers;
    private final Map<HubEventProto.PayloadCase, HubEventProtoMapper> protoMappers;
    private final EventProducer eventProducer;


    public HubEventHandler(
            List<HubEventDtoMapper<?>> dtoMappersList,
            List<HubEventProtoMapper> protoMappersList,
            EventProducer eventProducer
    ) {
        this.dtoMappers = dtoMappersList.stream()
                .collect(Collectors.toMap(
                        HubEventDtoMapper::getSupportedType,
                        Function.identity()
                ));
        this.protoMappers = protoMappersList.stream()
                .collect(Collectors.toMap(
                        HubEventProtoMapper::getSupportedPayloadCase,
                        Function.identity()
                ));
        this.eventProducer = eventProducer;
    }

    public void handle(HubEventDto event) {
        var mapper = dtoMappers.get(event.getClass());
        if (mapper == null) {
            throw new IllegalArgumentException("Не найден маппер для " + event.getType());
        }

        HubEventAvro hubEventAvro = HubEventAvro.newBuilder()
                .setHubId(event.getHubId())
                .setTimestamp(event.getTimestamp())
                .setPayload(mapper.map(event))
                .build();

        eventProducer.sendHubEvent(hubEventAvro);
    }

    public void handle(HubEventProto event) {
        var mapper = protoMappers.get(event.getPayloadCase());
        if (mapper == null) {
            throw new IllegalArgumentException("Не найден маппер для " + event.getPayloadCase());
        }

        HubEventAvro hubEventAvro = HubEventAvro.newBuilder()
                .setHubId(event.getHubId())
                .setTimestamp(Instant.ofEpochSecond(
                        event.getTimestamp().getSeconds(),
                        event.getTimestamp().getNanos()
                ))
                .setPayload(mapper.mapPayload(event))
                .build();

        eventProducer.sendHubEvent(hubEventAvro);
    }
}
