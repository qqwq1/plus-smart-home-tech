package ru.leshchev.mapper.sensor.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.MotionSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.MotionSensorAvro;

@Component
public class MotionSensorEventDtoMapper implements SensorEventDtoMapper<MotionSensorEventDto> {
    @Override
    public Class<MotionSensorEventDto> getSupportedType() {
        return MotionSensorEventDto.class;
    }

    @Override
    public MotionSensorAvro mapPayload(MotionSensorEventDto event) {
        return MotionSensorAvro.newBuilder()
                .setLinkQuality(event.getLinkQuality())
                .setMotion(event.getMotion())
                .setVoltage(event.getVoltage())
                .build();
    }
}
