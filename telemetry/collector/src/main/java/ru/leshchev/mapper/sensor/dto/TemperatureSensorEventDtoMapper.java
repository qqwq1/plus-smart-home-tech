package ru.leshchev.mapper.sensor.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.TemperatureSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.TemperatureSensorAvro;

@Component
public class TemperatureSensorEventDtoMapper implements SensorEventDtoMapper<TemperatureSensorEventDto> {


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
