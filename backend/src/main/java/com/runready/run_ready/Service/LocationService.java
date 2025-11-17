package com.runready.run_ready.Service;

import com.runready.run_ready.DTO.LocationDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class LocationService {

    private final WebClient locationWebClient;

    @Autowired
    public LocationService(WebClient locationWebClient) {
        this.locationWebClient = locationWebClient;
    }

    public LocationDTO getLocationData() {
        // just uses the baseURL
        return locationWebClient.get()
                .retrieve().bodyToMono(LocationDTO.class).block();
    }

}
