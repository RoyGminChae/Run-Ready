package com.runready.run_ready.Service;

import com.runready.run_ready.DTO.WeatherDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class WeatherService {

    private final WebClient weatherWebClient;
    private final String apiKey;

    @Autowired
    public WeatherService(WebClient weatherWebClient,
                          @Value("${openweatherapp.api.key}") String apiKey) {
        this.weatherWebClient = weatherWebClient;
        this.apiKey = apiKey;
    }

    public WeatherDTO getWeatherData(double latitude, double longitude) {
        return weatherWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("lat", latitude)
                        .queryParam("lon", longitude)
                        .queryParam("units", "imperial")
                        .queryParam("appid", apiKey)
                        .build())
                .retrieve()
                .bodyToMono(WeatherDTO.class)
                .block();
    }
}
