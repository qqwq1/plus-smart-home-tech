package ru.leshchev.mapper.hub;

import org.apache.avro.specific.SpecificRecord;
import ru.leshchev.dto.hub.HubEventDto;

public interface HubEventMapper<T extends HubEventDto> {
    Class<T> getSupportedType();

    SpecificRecord mapPayload(T event);

    default SpecificRecord map(HubEventDto eventDto) {
        return mapPayload(getSupportedType().cast(eventDto));
    }
}
