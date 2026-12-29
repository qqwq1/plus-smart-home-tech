package ru.leshchev.mapper.hub.dto;

import org.springframework.stereotype.Component;
import ru.leshchev.dto.hub.DeviceActionDto;
import ru.leshchev.dto.hub.ScenarioAddedEventDto;
import ru.leshchev.dto.hub.ScenarioConditionDto;
import ru.yandex.practicum.kafka.telemetry.event.*;

@Component
public class ScenarioAddedEventDtoMapper implements HubEventDtoMapper<ScenarioAddedEventDto> {
    @Override
    public Class<ScenarioAddedEventDto> getSupportedType() {
        return ScenarioAddedEventDto.class;
    }

    @Override
    public ScenarioAddedEventAvro mapPayload(ScenarioAddedEventDto event) {
        return ScenarioAddedEventAvro.newBuilder()
                .setName(event.getName())
                .setActions(
                        event.getActions().stream()
                                .map(this::mapToDeviceActionAvro)
                                .toList()
                )
                .setConditions(
                        event.getConditions().stream()
                                .map(this::mapToScenarioConditionAvro)
                                .toList())
                .build();
    }

    private DeviceActionAvro mapToDeviceActionAvro(DeviceActionDto actionDto) {
        return DeviceActionAvro.newBuilder()
                .setSensorId(actionDto.getSensorId())
                .setValue(actionDto.getValue())
                .setType(ActionTypeAvro.valueOf(actionDto.getType().getAvroName()))
                .build();
    }

    private ScenarioConditionAvro mapToScenarioConditionAvro(ScenarioConditionDto conditionDto) {
        return ScenarioConditionAvro.newBuilder()
                .setSensorId(conditionDto.getSensorId())
                .setValue(conditionDto.getValue())
                .setOperation(ConditionOperationAvro.valueOf(conditionDto.getOperation().getAvroName()))
                .setType(ConditionTypeAvro.valueOf(conditionDto.getType().getAvroName()))
                .build();
    }
}
