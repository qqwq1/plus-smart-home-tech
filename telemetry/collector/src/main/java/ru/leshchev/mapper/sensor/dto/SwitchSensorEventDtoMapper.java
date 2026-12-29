package ru.leshchev.mapper.sensor.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.SwitchSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.SwitchSensorAvro;

@Component
public class SwitchSensorEventDtoMapper implements SensorEventDtoMapper<SwitchSensorEventDto> {
    @Override
    public Class<SwitchSensorEventDto> getSupportedType() {
        return SwitchSensorEventDto.class;
    }

    @Override
    public SwitchSensorAvro mapPayload(SwitchSensorEventDto event) {
        return SwitchSensorAvro.newBuilder()
                .setState(event.getState())
                .build();
    }
}
