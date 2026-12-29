package ru.leshchev.mapper.sensor.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.LightSensorProto;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;
import ru.yandex.practicum.kafka.telemetry.event.LightSensorAvro;

@Component
public class LightSensorEventProtoMapper implements SensorEventProtoMapper {
    @Override
    public SensorEventProto.PayloadCase getSupportedPayloadCase() {
        return SensorEventProto.PayloadCase.LIGHT_SENSOR;
    }

    @Override
    public LightSensorAvro mapPayload(SensorEventProto event) {
        LightSensorProto lightSensorProto = event.getLightSensor();
        return LightSensorAvro.newBuilder()
                .setLuminosity(lightSensorProto.getLuminosity())
                .setLinkQuality(lightSensorProto.getLinkQuality())
                .build();
    }
}
