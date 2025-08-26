package com.weatherhub.weather_service.domain;

public record WeatherDTO(
        String time,
        double temperature,
        double windspeed,
        double winddirection,
        int weathercode
) { }
