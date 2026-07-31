package com.weatherjournal.repository;

import com.weatherjournal.entity.WeatherEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WeatherEntryRepository extends JpaRepository<WeatherEntry, Long> {

    List<WeatherEntry> findAllByOrderBySnapshotAtDesc();
}
