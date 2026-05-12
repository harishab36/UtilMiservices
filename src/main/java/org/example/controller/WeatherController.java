package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.dto.WeatherDTO;
import org.example.service.WeatherService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    /**
     * Get weather by city name
     * Example: GET /api/weather/city?name=London
     */
    @GetMapping("/city")
    public ResponseEntity<WeatherDTO> getWeatherByCity(@RequestParam String name) {
        try {
            log.info("Request received for weather by city: {}", name);
            WeatherDTO weather = weatherService.getWeatherByCity(name);
            return ResponseEntity.ok(weather);
        } catch (Exception e) {
            log.error("Error getting weather for city: {}", name, e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Get weather by coordinates (latitude and longitude)
     * Example: GET /api/weather/coordinates?latitude=51.5074&longitude=-0.1278
     */
    @GetMapping("/coordinates")
    public ResponseEntity<WeatherDTO> getWeatherByCoordinates(
            @RequestParam Double latitude,
            @RequestParam Double longitude) {
        try {
            log.info("Request received for weather by coordinates - Lat: {}, Lon: {}", latitude, longitude);
            WeatherDTO weather = weatherService.getWeatherByCoordinates(latitude, longitude);
            return ResponseEntity.ok(weather);
        } catch (Exception e) {
            log.error("Error getting weather for coordinates - Lat: {}, Lon: {}", latitude, longitude, e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Get weather by zip code
     * Example: GET /api/weather/zipcode?code=10001&country=US
     */
    @GetMapping("/zipcode")
    public ResponseEntity<WeatherDTO> getWeatherByZipCode(
            @RequestParam String code,
            @RequestParam(required = false) String country) {
        try {
            log.info("Request received for weather by zip code: {} - Country: {}", code, country);
            WeatherDTO weather = weatherService.getWeatherByZipCode(code, country);
            return ResponseEntity.ok(weather);
        } catch (Exception e) {
            log.error("Error getting weather for zip code: {}", code, e);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    /**
     * Health check endpoint
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Weather API is running");
    }
}

