package ru.leshchev.mapper.hub.dto;

import org.apache.avro.specific.SpecificRecord;
import ru.leshchev.dto.hub.HubEventDto;

public interface HubEventDtoMapper<T extends HubEventDto> {
    Class<T> getSupportedType();

    SpecificRecord mapPayload(T event);

    default SpecificRecord map(HubEventDto eventDto) {
        return mapPayload(getSupportedType().cast(eventDto));
    }
}
