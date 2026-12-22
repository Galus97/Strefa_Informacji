package pl.strefainformacji.service.external;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pl.strefainformacji.component.TextMessages;
import pl.strefainformacji.dto.external.WeatherResponse;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
@RequiredArgsConstructor
public class WeatherClient {
    private final ObjectMapper objectMapper;

    @Value("${weather.apikey}")
    private String apiKey;

    public WeatherResponse getWeather(String city) {
        HttpClient httpClient = HttpClient.newHttpClient();
        String url = TextMessages.WEATHER_API_URL.formatted(apiKey, city);
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(), WeatherResponse.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
