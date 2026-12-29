package ru.leshchev.mapper.sensor.proto;

import org.apache.avro.specific.SpecificRecord;
import ru.yandex.practicum.grpc.telemetry.event.SensorEventProto;

public interface SensorEventProtoMapper {

    SensorEventProto.PayloadCase getSupportedPayloadCase();

    SpecificRecord mapPayload(SensorEventProto event);
}
