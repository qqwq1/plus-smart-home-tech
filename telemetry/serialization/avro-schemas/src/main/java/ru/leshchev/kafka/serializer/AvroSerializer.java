package ru.leshchev.kafka.serializer;


import org.apache.avro.Schema;
import org.apache.avro.io.BinaryEncoder;
import org.apache.avro.io.DatumWriter;
import org.apache.avro.io.EncoderFactory;
import org.apache.avro.specific.SpecificDatumWriter;
import org.apache.avro.specific.SpecificRecord;
import org.apache.kafka.common.errors.SerializationException;
import org.apache.kafka.common.serialization.Serializer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class AvroSerializer implements Serializer<SpecificRecord> {

    private final Map<Schema, DatumWriter<SpecificRecord>> writers =
            new ConcurrentHashMap<>();

    @Override
    public byte[] serialize(String topic, SpecificRecord data) {

        if (data == null) {
            return null;
        }

        try {
            ByteArrayOutputStream output = new ByteArrayOutputStream();
            DatumWriter<SpecificRecord> writer = writers.computeIfAbsent(
                    data.getSchema(),
                    SpecificDatumWriter::new
            );
            BinaryEncoder encoder = EncoderFactory.get().binaryEncoder(output, null);

            writer.write(data, encoder);
            encoder.flush();

            return output.toByteArray();
        } catch (IOException | RuntimeException e) {
            throw new SerializationException(
                    "Ошибка сериализации сообщения для топика " + topic, e);
        }
    }
}
