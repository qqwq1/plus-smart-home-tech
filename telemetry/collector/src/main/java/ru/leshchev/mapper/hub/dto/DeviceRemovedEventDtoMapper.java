package ru.leshchev.mapper.hub.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.hub.DeviceRemovedEventDto;
import ru.yandex.practicum.kafka.telemetry.event.DeviceRemovedEventAvro;

@Component
public class DeviceRemovedEventDtoMapper implements HubEventDtoMapper<DeviceRemovedEventDto> {
    @Override
    public Class<DeviceRemovedEventDto> getSupportedType() {
        return DeviceRemovedEventDto.class;
    }

    @Override
    public DeviceRemovedEventAvro mapPayload(DeviceRemovedEventDto event) {
        return DeviceRemovedEventAvro.newBuilder()
                .setId(event.getId())
                .build();
    }
}
