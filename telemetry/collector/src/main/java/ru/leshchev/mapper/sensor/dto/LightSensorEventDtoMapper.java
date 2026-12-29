package ru.leshchev.mapper.sensor.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.LightSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.LightSensorAvro;

@Component
public class LightSensorEventDtoMapper implements SensorEventDtoMapper<LightSensorEventDto> {
    @Override
    public Class<LightSensorEventDto> getSupportedType() {
        return LightSensorEventDto.class;
    }

    @Override
    public LightSensorAvro mapPayload(LightSensorEventDto event) {
        return LightSensorAvro.newBuilder()
                .setLinkQuality(event.getLinkQuality())
                .setLuminosity(event.getLuminosity())
                .build();
    }
}
