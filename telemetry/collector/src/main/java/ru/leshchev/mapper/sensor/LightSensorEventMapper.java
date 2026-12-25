package ru.leshchev.mapper.sensor;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.sensor.LightSensorEventDto;
import ru.yandex.practicum.kafka.telemetry.event.LightSensorAvro;

@Component
public class LightSensorEventMapper implements SensorEventMapper<LightSensorEventDto> {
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
