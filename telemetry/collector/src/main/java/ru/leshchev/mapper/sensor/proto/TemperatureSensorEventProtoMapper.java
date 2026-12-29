package ru.leshchev.mapper.sensor.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;
import ru.yandex.practicum.grpc.telemetry.event.TemperatureSensorProto;
import ru.yandex.practicum.kafka.telemetry.event.TemperatureSensorAvro;

@Component
public class TemperatureSensorEventProtoMapper implements SensorEventProtoMapper {
    @Override
    public SensorEventProto.PayloadCase getSupportedPayloadCase() {
        return SensorEventProto.PayloadCase.TEMPERATURE_SENSOR;
    }

    @Override
    public TemperatureSensorAvro mapPayload(SensorEventProto event) {
        TemperatureSensorProto temperatureSensor = event.getTemperatureSensor();
        return TemperatureSensorAvro.newBuilder()
                .setTemperatureF(temperatureSensor.getTemperatureF())
                .setTemperatureC(temperatureSensor.getTemperatureC())
                .build();
    }
}
