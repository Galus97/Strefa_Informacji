package pl.strefainformacji.service.external;

import pl.strefainformacji.dto.external.WeatherResponse;

public interface WeatherClient {

    WeatherResponse getWeather(String city);
}
