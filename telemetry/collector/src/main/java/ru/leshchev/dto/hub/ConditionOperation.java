package ru.leshchev.dto.hub;

import lombok.Getter;

@Getter
public enum ConditionOperation {
    EQUALS("EQUALS"),
    GREATER_THAN("GREATER_THAN"),
    LOWER_THAN("LOWER_THAN");

    private final String avroName;

    ConditionOperation(String avroName) {
        this.avroName = avroName;
    }
}
