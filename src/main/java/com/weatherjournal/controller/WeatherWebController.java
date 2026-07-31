package com.weatherjournal.controller;

import com.weatherjournal.dto.WeatherRequest;
import com.weatherjournal.dto.WeatherSnapshot;
import com.weatherjournal.service.WeatherSnapshotService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WeatherWebController {

    private final WeatherSnapshotService weatherSnapshotService;

    public WeatherWebController(WeatherSnapshotService weatherSnapshotService) {
        this.weatherSnapshotService = weatherSnapshotService;
    }

    @GetMapping("/")
    public String listSnapshots(Model model) {
        model.addAttribute("snapshots", weatherSnapshotService.listSnapshots());
        return "index";
    }

    @GetMapping("/snapshots/new")
    public String showCreateForm(Model model) {
        model.addAttribute("weatherRequest", new WeatherRequest());
        return "new-snapshot";
    }

    @PostMapping("/snapshots")
    public String createSnapshot(
            @Valid @ModelAttribute("weatherRequest") WeatherRequest weatherRequest,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "new-snapshot";
        }

        weatherSnapshotService.createSnapshot(weatherRequest);
        return "redirect:/";
    }

    @GetMapping("/snapshots/{id}")
    public String snapshotDetail(@PathVariable long id, Model model) {
        WeatherSnapshot snapshot = weatherSnapshotService.getSnapshot(id);
        model.addAttribute("snapshot", snapshot);
        return "snapshot-detail";
    }
}
