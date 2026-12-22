package ru.leshchev.mapper.sensor;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.ClimateSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.ClimateSensorAvro;

@Component
public class ClimateSensorEventMapper implements SensorEventMapper<ClimateSensorEventDto> {
    @Override
    public Class<ClimateSensorEventDto> getSupportedType() {
        return ClimateSensorEventDto.class;
    }

    @Override
    public ClimateSensorAvro mapPayload(ClimateSensorEventDto event) {
        return ClimateSensorAvro.newBuilder()
                .setTemperatureC(event.getTemperatureC())
                .setHumidity(event.getHumidity())
                .setCo2Level(event.getCo2Level())
                .build();
    }
}
