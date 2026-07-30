package com.weatherjournal.dto;

import jakarta.validation.constraints.NotBlank;

public class WeatherRequest {

    @NotBlank
    private String city;

    @NotBlank
    private String note;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
