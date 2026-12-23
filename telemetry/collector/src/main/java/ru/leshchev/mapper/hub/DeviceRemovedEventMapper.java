package ru.leshchev.mapper.hub;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.hub.DeviceRemovedEventDto;
import ru.yandex.practicum.kafka.telemetry.event.DeviceRemovedEventAvro;

@Component
public class DeviceRemovedEventMapper implements HubEventMapper<DeviceRemovedEventDto> {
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
