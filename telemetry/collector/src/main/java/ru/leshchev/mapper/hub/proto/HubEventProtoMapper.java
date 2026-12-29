package ru.leshchev.mapper.hub.proto;

import org.apache.avro.specific.SpecificRecord;
import ru.yandex.practicum.grpc.telemetry.event.HubEventProto;

public interface HubEventProtoMapper {
    HubEventProto.PayloadCase getSupportedPayloadCase();

    SpecificRecord mapPayload(HubEventProto event);
}
