package ru.leshchev.mapper.hub.proto;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.grpc.telemetry.event.DeviceActionProto;
import ru.yandex.practicum.grpc.telemetry.event.HubEventProto;
import ru.yandex.practicum.grpc.telemetry.event.ScenarioAddedEventProto;
import ru.yandex.practicum.grpc.telemetry.event.ScenarioConditionProto;
import ru.yandex.practicum.kafka.telemetry.event.*;

@Component
public class ScenarioAddedEventProtoMapper implements HubEventProtoMapper {
    @Override
    public HubEventProto.PayloadCase getSupportedPayloadCase() {
        return HubEventProto.PayloadCase.SCENARIO_ADDED;
    }

    @Override
    public ScenarioAddedEventAvro mapPayload(HubEventProto event) {
        ScenarioAddedEventProto scenarioAddedEventProto = event.getScenarioAdded();
        return ScenarioAddedEventAvro.newBuilder()
                .setName(scenarioAddedEventProto.getName())
                .setConditions(scenarioAddedEventProto.getConditionList().stream()
                        .map(this::mapToScenarioConditionAvro)
                        .toList())
                .setActions(scenarioAddedEventProto.getActionList().stream()
                        .map(this::mapToDeviceActionAvro)
                        .toList())
                .build();
    }

    private ScenarioConditionAvro mapToScenarioConditionAvro(ScenarioConditionProto condition) {
        return ScenarioConditionAvro.newBuilder()
                .setSensorId(condition.getSensorId())
                .setType(ConditionTypeAvro.valueOf(condition.getType().name()))
                .setOperation(ConditionOperationAvro.valueOf(condition.getOperation().name()))
                .setValue(switch (condition.getValueCase()) {
                    case BOOL_VALUE -> condition.getBoolValue();
                    case INT_VALUE -> condition.getIntValue();
                    case VALUE_NOT_SET -> null;
                })
                .build();
    }

    private DeviceActionAvro mapToDeviceActionAvro(DeviceActionProto action) {
        return DeviceActionAvro.newBuilder()
                .setSensorId(action.getSensorId())
                .setType(ActionTypeAvro.valueOf(action.getType().name()))
                .setValue(action.hasValue() ? action.getValue() : null)
                .build();
    }
}
