package ru.leshchev.mapper.sensor;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.TemperatureSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.TemperatureSensorAvro;

@Component
public class TemperatureSensorEventMapper implements SensorEventMapper<TemperatureSensorEventDto> {


    @Override
    public Class<TemperatureSensorEventDto> getSupportedType() {
        return TemperatureSensorEventDto.class;
    }

    @Override
    public TemperatureSensorAvro mapPayload(TemperatureSensorEventDto event) {
        return TemperatureSensorAvro.newBuilder()
                .setTemperatureC(event.getTemperatureC())
                .setTemperatureF(event.getTemperatureF())
                .build();
    }
}
