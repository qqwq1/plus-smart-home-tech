package ru.leshchev.mapper.hub.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.hub.DeviceAddedEventDto;
import ru.yandex.practicum.kafka.telemetry.event.DeviceAddedEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.DeviceTypeAvro;

@Component
public class DeviceAddedEventDtoMapper implements HubEventDtoMapper<DeviceAddedEventDto> {
    @Override
    public Class<DeviceAddedEventDto> getSupportedType() {
        return DeviceAddedEventDto.class;
    }

    @Override
    public DeviceAddedEventAvro mapPayload(DeviceAddedEventDto event) {
        return DeviceAddedEventAvro.newBuilder()
                .setId(event.getId())
                .setType(DeviceTypeAvro.valueOf(event.getDeviceType().getAvroName()))
                .build();
    }
}
