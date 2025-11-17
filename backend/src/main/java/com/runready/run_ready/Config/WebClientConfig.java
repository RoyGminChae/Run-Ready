package com.runready.run_ready.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient weatherWebClient() {
        return WebClient.builder()
                .baseUrl("https://api.openweathermap.org/data/2.5/weather")
                .build();
    }

    @Bean
    public WebClient locationWebClient() {
        return WebClient.builder()
                .baseUrl("http://ip-api.com/json")
                .build();
    }
}
