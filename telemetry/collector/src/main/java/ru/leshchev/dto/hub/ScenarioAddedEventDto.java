package ru.leshchev.dto.hub;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ScenarioAddedEventDto extends HubEventDto {
    @NotBlank
    @Size(min = 3)
    private String name;

    @NotEmpty
    private List<@NotNull @Valid ScenarioConditionDto> conditions;

    @NotEmpty
    private List<@NotNull @Valid DeviceActionDto> actions;

    @Override
    public HubEventType getType() {
        return HubEventType.SCENARIO_ADDED;
    }
}
