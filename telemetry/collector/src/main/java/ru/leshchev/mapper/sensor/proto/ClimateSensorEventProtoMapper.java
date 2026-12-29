package ru.leshchev.mapper.sensor.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.ClimateSensorProto;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;
import ru.yandex.practicum.kafka.telemetry.event.ClimateSensorAvro;

@Component
public class ClimateSensorEventProtoMapper implements SensorEventProtoMapper {
    @Override
    public SensorEventProto.PayloadCase getSupportedPayloadCase() {
        return SensorEventProto.PayloadCase.CLIMATE_SENSOR;
    }

    @Override
    public ClimateSensorAvro mapPayload(SensorEventProto event) {
        ClimateSensorProto climateSensorProto = event.getClimateSensor();
        return ClimateSensorAvro.newBuilder()
                .setTemperatureC(climateSensorProto.getTemperatureC())
                .setHumidity(climateSensorProto.getHumidity())
                .setCo2Level(climateSensorProto.getCo2Level())
                .build();
    }
}
