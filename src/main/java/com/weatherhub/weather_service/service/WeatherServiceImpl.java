package com.weatherhub.weather_service.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.weatherhub.weather_service.domain.WeatherDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WeatherServiceImpl implements WeatherService{

    private final WebClient.Builder webClientBuilder;

    public WeatherServiceImpl(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @Override
    public Mono<WeatherDTO> current(double lat, double lon) {
        WebClient webClient = webClientBuilder.baseUrl("https://api.open-meteo.com/v1/forecast").build();

        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("latitude", lat)
                        .queryParam("longitude", lon)
                        .queryParam("current_weather", true)
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .map(json -> {
                    JsonNode current = json.path("current_weather");
                    return new WeatherDTO(
                            current.path("time").asText("N/A"),
                            current.path("temperature").asDouble(0.0),
                            current.path("windspeed").asDouble(0.0),
                            current.path("winddirection").asDouble(0.0),
                            current.path("weathercode").asInt(0)
                    );
                })
                .onErrorResume(e -> {
                    // Manejo de errores generales
                    return Mono.just(new WeatherDTO("Error", 0.0, 0.0, 0.0, 0));
                });

    }
}
