package ru.leshchev.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "kafka")
public record KafkaProperties(
        String bootstrapServers,
        Consumer consumer,
        Topics topics
) {

    public record Consumer(
            String groupId,
            Boolean enableAutoCommit,
            String autoOffsetReset,
            Integer maxPollRecords,
            Duration pollTimeout
    ) {
    }

    public record Topics(
            String sensors,
            String snapshots
    ) {
    }
}
