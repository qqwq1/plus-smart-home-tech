package ru.leshchev.dto.hub;

import lombok.Getter;

@Getter
public enum ConditionType {
    MOTION("MOTION"),
    LUMINOSITY("LUMINOSITY"),
    SWITCH("SWITCH"),
    TEMPERATURE("TEMPERATURE"),
    CO2LEVEL("CO2LEVEL"),
    HUMIDITY("HUMIDITY");

    private final String avroName;

    ConditionType(String avroName) {
        this.avroName = avroName;
    }
}
