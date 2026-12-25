package ru.leshchev.mapper.sensor;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.SwitchSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.SwitchSensorAvro;

@Component
public class SwitchSensorEventMapper implements SensorEventMapper<SwitchSensorEventDto> {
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
