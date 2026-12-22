package pl.strefainformacji.dto.external;

import lombok.Data;

@Data
public class WeatherResponse {
    private LocationData location;
    private CurrentWeather current;
}
