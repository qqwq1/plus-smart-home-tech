package ru.leshchev.dto.hub;

import lombok.Getter;

@Getter
public enum ActionType {
    ACTIVATE("ACTIVATE"),
    DEACTIVATE("DEACTIVATE"),
    INVERSE("INVERSE"),
    SET_VALUE("SET_VALUE");

    private final String avroName;

    ActionType(String avroName) {
        this.avroName = avroName;
    }
}
