package ru.leshchev.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.leshchev.dto.hub.HubEventDto;
import ru.leshchev.dto.sensor.SensorEventDto;
import ru.leshchev.handler.HubEventHandler;
import ru.leshchev.handler.SensorEventHandler;

@RestController
@RequestMapping(value = "/events", consumes = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class EventControllerRest {
    private final SensorEventHandler sensorEventHandler;
    private final HubEventHandler hubEventHandler;

    @PostMapping("/sensors")
    public ResponseEntity<Void> collectSensorEvent(@Valid @RequestBody SensorEventDto sensorEvent) {
        sensorEventHandler.handle(sensorEvent);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/hubs")
    public ResponseEntity<Void> collectHubEvent(@Valid @RequestBody HubEventDto hubEvent) {
        hubEventHandler.handle(hubEvent);
        return ResponseEntity.ok().build();
    }
}
