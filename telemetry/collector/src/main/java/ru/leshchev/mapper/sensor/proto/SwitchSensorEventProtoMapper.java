package ru.leshchev.mapper.sensor.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;
import ru.yandex.practicum.grpc.telemetry.event.SwitchSensorProto;
import ru.yandex.practicum.kafka.telemetry.event.SwitchSensorAvro;

@Component
public class SwitchSensorEventProtoMapper implements SensorEventProtoMapper {
    @Override
    public SensorEventProto.PayloadCase getSupportedPayloadCase() {
        return SensorEventProto.PayloadCase.SWITCH_SENSOR;
    }

    @Override
    public SwitchSensorAvro mapPayload(SensorEventProto event) {
        SwitchSensorProto switchSensorProto = event.getSwitchSensor();
        return SwitchSensorAvro.newBuilder()
                .setState(switchSensorProto.getState())
                .build();
    }
}
