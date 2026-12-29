package ru.leshchev.mapper.hub.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.DeviceAddedEventProto;
import ru.yandex.practicum.grpc.telemetry.event.HubEventProto;
import ru.yandex.practicum.kafka.telemetry.event.DeviceAddedEventAvro;
import ru.yandex.practicum.kafka.telemetry.event.DeviceTypeAvro;

@Component
public class DeviceAddedEventProtoMapper implements HubEventProtoMapper {
    @Override
    public HubEventProto.PayloadCase getSupportedPayloadCase() {
        return HubEventProto.PayloadCase.DEVICE_ADDED;
    }

    @Override
    public DeviceAddedEventAvro mapPayload(HubEventProto event) {
        DeviceAddedEventProto deviceAddedEventProto = event.getDeviceAdded();
        return DeviceAddedEventAvro.newBuilder()
                .setType(DeviceTypeAvro.valueOf(deviceAddedEventProto.getType().name()))
                .setId(deviceAddedEventProto.getId())
                .build();
    }
}
