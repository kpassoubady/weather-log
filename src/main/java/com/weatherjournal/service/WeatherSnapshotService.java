package com.weatherjournal.service;

import com.weatherjournal.dto.WeatherRequest;
import com.weatherjournal.dto.WeatherSnapshot;
import com.weatherjournal.entity.WeatherEntry;
import com.weatherjournal.repository.WeatherEntryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WeatherSnapshotService {

    private final WeatherEntryRepository weatherEntryRepository;

    public WeatherSnapshotService(WeatherEntryRepository weatherEntryRepository) {
        this.weatherEntryRepository = weatherEntryRepository;
    }

    public List<WeatherSnapshot> listSnapshots() {
        return weatherEntryRepository.findAllByOrderBySnapshotAtDesc().stream()
                .map(this::toSnapshot)
                .toList();
    }

    public WeatherSnapshot getSnapshot(long id) {
        WeatherEntry entry = weatherEntryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Snapshot not found: " + id));
        return toSnapshot(entry);
    }

    public WeatherSnapshot createSnapshot(WeatherRequest request) {
        WeatherEntry entry = new WeatherEntry();
        entry.setCity(request.getCity().trim());
        entry.setSnapshotAt(request.getDateTime());
        entry.setTemperatureC(request.getTemperatureC());
        entry.setHumidity(request.getHumidity());
        entry.setCondition(request.getCondition().trim());
        entry.setWindSpeed(request.getWindSpeed());
        entry.setNotes(request.getNotes());
        entry.setCreatedAt(LocalDateTime.now());

        WeatherEntry saved = weatherEntryRepository.save(entry);
        return toSnapshot(saved);
    }

    private WeatherSnapshot toSnapshot(WeatherEntry entry) {
        WeatherSnapshot snapshot = new WeatherSnapshot();
        snapshot.setId(entry.getId());
        snapshot.setCity(entry.getCity());
        snapshot.setDateTime(entry.getSnapshotAt());
        snapshot.setTemperatureC(entry.getTemperatureC());
        snapshot.setHumidity(entry.getHumidity());
        snapshot.setCondition(entry.getCondition());
        snapshot.setWindSpeed(entry.getWindSpeed());
        snapshot.setNotes(entry.getNotes());
        return snapshot;
    }
}
