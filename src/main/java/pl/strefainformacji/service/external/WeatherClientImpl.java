package pl.strefainformacji.service.external;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import pl.strefainformacji.component.ErrorMessages;
import pl.strefainformacji.component.MessageService;
import pl.strefainformacji.component.TextMessages;
import pl.strefainformacji.dto.external.WeatherResponse;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

@Slf4j
@Component
@RequiredArgsConstructor
public class WeatherClientImpl implements WeatherClient {
    private final ObjectMapper objectMapper;
    private final MessageService messageService;
    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Value("${weather.apikey}")
    private String apiKey;

    public WeatherResponse getWeather(String city) {
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String url = TextMessages.WEATHER_API_URL.formatted(apiKey, encodedCity);
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .build();

        try {
            HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                log.error("Weather API error: {} - {}", response.statusCode(), response.body());
                throw new RuntimeException(messageService.getMessage(ErrorMessages.WEATHER_API_ERROR));
            }
            return objectMapper.readValue(response.body(), WeatherResponse.class);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Weather API request interrupted", e);
            throw new RuntimeException(messageService.getMessage(ErrorMessages.WEATHER_API_INTERRUPTED), e);
        } catch (IOException e) {
            log.error("Failed to call weather API", e);
            throw new RuntimeException(messageService.getMessage(ErrorMessages.WEATHER_API_CALL_FAILED), e);
        }
    }
}
