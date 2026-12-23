package ru.leshchev.mapper.hub;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.hub.ScenarioRemovedEventDto;
import ru.yandex.practicum.kafka.telemetry.event.ScenarioRemovedEventAvro;

@Component
public class ScenarioRemovedEventMapper implements HubEventMapper<ScenarioRemovedEventDto> {
    @Override
    public Class<ScenarioRemovedEventDto> getSupportedType() {
        return ScenarioRemovedEventDto.class;
    }

    @Override
    public ScenarioRemovedEventAvro mapPayload(ScenarioRemovedEventDto event) {
        return ScenarioRemovedEventAvro.newBuilder()
                .setName(event.getName())
                .build();
    }
}
