package ru.leshchev.mapper.sensor.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.MotionSensorProto;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;
import ru.yandex.practicum.kafka.telemetry.event.MotionSensorAvro;

@Component
public class MotionSensorEventProtoMapper implements SensorEventProtoMapper {
    @Override
    public SensorEventProto.PayloadCase getSupportedPayloadCase() {
        return SensorEventProto.PayloadCase.MOTION_SENSOR;
    }

    @Override
    public MotionSensorAvro mapPayload(SensorEventProto event) {
        MotionSensorProto motionSensorProto = event.getMotionSensor();
        return MotionSensorAvro.newBuilder()
                .setMotion(motionSensorProto.getMotion())
                .setVoltage(motionSensorProto.getVoltage())
                .setLinkQuality(motionSensorProto.getLinkQuality())
                .build();
    }
}
