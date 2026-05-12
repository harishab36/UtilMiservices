package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WeatherDTO {

    private String cityName;

    private String country;

    private Double latitude;

    private Double longitude;

    @JsonProperty("temperature")
    private Double temperature;

    @JsonProperty("feels_like")
    private Double feelsLike;

    @JsonProperty("temp_min")
    private Double tempMin;

    @JsonProperty("temp_max")
    private Double tempMax;

    private Integer humidity;

    private Integer pressure;

    private String weatherMain;

    private String weatherDescription;

    @JsonProperty("wind_speed")
    private Double windSpeed;

    private Integer cloudPercentage;

    private Long sunrise;

    private Long sunset;
}

