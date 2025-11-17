package com.runready.run_ready.Controller;

import com.runready.run_ready.DTO.CalculationDTO;
import com.runready.run_ready.DTO.LocationDTO;
import com.runready.run_ready.Service.CalculationService;
import com.runready.run_ready.Service.LocationService;
import com.runready.run_ready.Service.WeatherService;
import com.runready.run_ready.DTO.WeatherDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1")
public class WeatherController {

    private final WeatherService weatherService;
    private final LocationService locationService;
    private final CalculationService calculationService;

    @Autowired
    public WeatherController(WeatherService weatherService,
                             LocationService locationService,
                             CalculationService calculationService) {
        this.weatherService = weatherService;
        this.locationService = locationService;
        this.calculationService = calculationService;
    }

    @GetMapping(path = "/weather-data")
    public WeatherDTO getWeatherData(@RequestParam double lat,
                                     @RequestParam double lon) {
        if (lat < -90.0 || lat > 90.0 || lon < -180.0 || lon > 180.0) {
            throw new IllegalArgumentException("Latitude or Longitude is not in range");
        }
        return weatherService.getWeatherData(lat, lon);
    }

    @GetMapping(path = "/location-data")
    public LocationDTO getLocationData() {
        return locationService.getLocationData();
    }

    @GetMapping(path = "/calculation")
    public CalculationDTO getCalculationData(@RequestParam double feelsLike) {
        return calculationService.getCalculationData(feelsLike);
    }



}
