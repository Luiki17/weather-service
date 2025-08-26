package com.weatherhub.weather_service.api;

import com.weatherhub.weather_service.domain.WeatherDTO;
import com.weatherhub.weather_service.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/ping")
    public Mono<String> ping() {
        return Mono.just("ok");
    }

    @GetMapping("/weather/current")
    public Mono<WeatherDTO> current(@RequestParam double lat,
                                    @RequestParam double lon) {
        return weatherService.current(lat, lon);
    }
}
