package com.weatherjournal.controller;

import com.weatherjournal.dto.WeatherRequest;
import com.weatherjournal.dto.WeatherSnapshot;
import com.weatherjournal.service.WeatherSnapshotService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/snapshots")
public class WeatherApiController {

    private final WeatherSnapshotService weatherSnapshotService;

    public WeatherApiController(WeatherSnapshotService weatherSnapshotService) {
        this.weatherSnapshotService = weatherSnapshotService;
    }

    @GetMapping
    public List<WeatherSnapshot> listSnapshots() {
        return weatherSnapshotService.listSnapshots();
    }

    @GetMapping("/{id}")
    public WeatherSnapshot getSnapshot(@PathVariable long id) {
        return weatherSnapshotService.getSnapshot(id);
    }

    @PostMapping
    public ResponseEntity<WeatherSnapshot> createSnapshot(@Valid @RequestBody WeatherRequest request) {
        WeatherSnapshot created = weatherSnapshotService.createSnapshot(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", exception.getMessage()));
    }
}
