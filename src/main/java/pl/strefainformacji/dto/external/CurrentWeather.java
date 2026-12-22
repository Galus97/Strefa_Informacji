package pl.strefainformacji.dto.external;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CurrentWeather {
    @JsonProperty("temp_c")
    private Double tempC;

    @JsonProperty("wind_kph")
    private Double windKph;

    @JsonProperty("pressure_mb")
    private Double pressureMb;

    private Integer humidity;

    private Integer cloud;
}
