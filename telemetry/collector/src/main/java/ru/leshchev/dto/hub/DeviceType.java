package ru.leshchev.dto.hub;

import lombok.Getter;

@Getter
public enum DeviceType {
    MOTION_SENSOR("MOTION_SENSOR"),
    TEMPERATURE_SENSOR("TEMPERATURE_SENSOR"),
    LIGHT_SENSOR("LIGHT_SENSOR"),
    CLIMATE_SENSOR("CLIMATE_SENSOR"),
    SWITCH_SENSOR("SWITCH_SENSOR");

    private final String avroName;

    DeviceType(String avroName) {
        this.avroName = avroName;
    }
}
