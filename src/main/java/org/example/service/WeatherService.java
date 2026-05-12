package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.dto.WeatherDTO;
import org.example.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url:https://api.openweathermap.org/data/2.5/weather}")
    private String apiUrl;

    private final RestTemplate restTemplate;

    public WeatherService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    /**
     * Get weather by city name
     */
    public WeatherDTO getWeatherByCity(String cityName) {
        try {
            log.info("Fetching weather for city: {}", cityName);

            String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                    .queryParam("q", cityName)
                    .queryParam("appid", apiKey)
                    .queryParam("units", "metric")
                    .toUriString();

            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            return mapWeatherResponseToDTO(response);
        } catch (Exception e) {
            log.error("Error fetching weather for city: {}", cityName, e);
            throw new RuntimeException("Failed to fetch weather data: " + e.getMessage());
        }
    }

    /**
     * Get weather by latitude and longitude
     */
    public WeatherDTO getWeatherByCoordinates(Double latitude, Double longitude) {
        try {
            log.info("Fetching weather for coordinates - Lat: {}, Lon: {}", latitude, longitude);

            String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                    .queryParam("lat", latitude)
                    .queryParam("lon", longitude)
                    .queryParam("appid", apiKey)
                    .queryParam("units", "metric")
                    .toUriString();

            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            return mapWeatherResponseToDTO(response);
        } catch (Exception e) {
            log.error("Error fetching weather for coordinates - Lat: {}, Lon: {}", latitude, longitude, e);
            throw new RuntimeException("Failed to fetch weather data: " + e.getMessage());
        }
    }

    /**
     * Get weather by zip code
     */
    public WeatherDTO getWeatherByZipCode(String zipCode, String countryCode) {
        try {
            log.info("Fetching weather for zip code: {}", zipCode);

            String query = countryCode != null ? zipCode + "," + countryCode : zipCode;
            String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                    .queryParam("zip", query)
                    .queryParam("appid", apiKey)
                    .queryParam("units", "metric")
                    .toUriString();

            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            return mapWeatherResponseToDTO(response);
        } catch (Exception e) {
            log.error("Error fetching weather for zip code: {}", zipCode, e);
            throw new RuntimeException("Failed to fetch weather data: " + e.getMessage());
        }
    }

    /**
     * Map WeatherResponse to WeatherDTO
     */
    private WeatherDTO mapWeatherResponseToDTO(WeatherResponse response) {
        if (response == null) {
            throw new RuntimeException("No weather data received from API");
        }

        WeatherResponse.MainWeatherInfo mainInfo = response.getMainWeatherInfo();
        WeatherResponse.Coordinates coords = response.getCoordinates();
        WeatherResponse.Wind wind = response.getWind();
        WeatherResponse.SystemData systemData = response.getSystemData();
        WeatherResponse.Weather weatherInfo = !response.getWeather().isEmpty() ? response.getWeather().get(0) : null;

        return WeatherDTO.builder()
                .cityName(response.getCityName())
                .country(systemData != null ? systemData.getCountry() : "")
                .latitude(coords != null ? coords.getLatitude() : null)
                .longitude(coords != null ? coords.getLongitude() : null)
                .temperature(mainInfo != null ? mainInfo.getTemperature() : null)
                .feelsLike(mainInfo != null ? mainInfo.getFeelsLike() : null)
                .tempMin(mainInfo != null ? mainInfo.getTempMin() : null)
                .tempMax(mainInfo != null ? mainInfo.getTempMax() : null)
                .humidity(mainInfo != null ? mainInfo.getHumidity() : null)
                .pressure(mainInfo != null ? mainInfo.getPressure() : null)
                .weatherMain(weatherInfo != null ? weatherInfo.getMain() : "")
                .weatherDescription(weatherInfo != null ? weatherInfo.getDescription() : "")
                .windSpeed(wind != null ? wind.getSpeed() : null)
                .cloudPercentage(response.getClouds() != null ? response.getClouds().getAll() : null)
                .sunrise(systemData != null ? systemData.getSunrise() : null)
                .sunset(systemData != null ? systemData.getSunset() : null)
                .build();
    }
}

