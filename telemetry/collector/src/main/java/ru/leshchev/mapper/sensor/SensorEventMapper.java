package ru.leshchev.mapper.sensor;

import org.apache.avro.specific.SpecificRecord;
import ru.leshchev.dto.sensor.SensorEventDto;

public interface SensorEventMapper<T extends SensorEventDto> {
    Class<T> getSupportedType();

    SpecificRecord mapPayload(T event);

    default SpecificRecord map(SensorEventDto eventDto) {
        return mapPayload(getSupportedType().cast(eventDto));
    }
}
