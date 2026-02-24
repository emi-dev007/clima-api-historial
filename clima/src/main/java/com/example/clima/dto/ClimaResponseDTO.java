package com.example.clima.dto;

import java.util.List;

public class ClimaResponseDTO {
    String name;
    MainDTO main;
    List<WeatherDTO> weather;

    public ClimaResponseDTO(){}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MainDTO getMain() {
        return main;
    }

    public void setMain(MainDTO main) {
        this.main = main;
    }

    public List<WeatherDTO> getWeather() {
        return weather;
    }

    public void setWeather(List<WeatherDTO> weather) {
        this.weather = weather;
    }
}
