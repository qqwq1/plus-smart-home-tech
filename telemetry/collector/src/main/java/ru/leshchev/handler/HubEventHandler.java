package ru.leshchev.handler;

import org.springframework.stereotype.Service;
import ru.leshchev.dto.hub.HubEventDto;
import ru.leshchev.mapper.hub.HubEventMapper;
import ru.leshchev.service.EventProducer;
import ru.yandex.practicum.kafka.telemetry.event.HubEventAvro;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class HubEventHandler {
    private final Map<Class<? extends HubEventDto>, HubEventMapper<?>> mappers;
    private final EventProducer eventProducer;


    public HubEventHandler(List<HubEventMapper<?>> mappersList, EventProducer eventProducer) {
        this.mappers = mappersList.stream()
                .collect(Collectors.toMap(
                        HubEventMapper::getSupportedType,
                        Function.identity()
                ));
        this.eventProducer = eventProducer;
    }

    public void handle(HubEventDto event) {
        var mapper = mappers.get(event.getClass());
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
}
