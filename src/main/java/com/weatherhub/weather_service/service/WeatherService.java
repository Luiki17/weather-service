package com.weatherhub.weather_service.service;

import com.weatherhub.weather_service.domain.WeatherDTO;
import reactor.core.publisher.Mono;

public interface WeatherService {
    Mono<WeatherDTO> current(double lat, double lon);
}
