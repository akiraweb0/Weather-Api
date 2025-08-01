package pe.isil.weather_app.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import pe.isil.weather_app.client.model.WeatherApiResponse;

import java.util.Optional;

@Component
public class WeatherApiClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    private static final String BASE_URL = "http://api.weatherapi.com/v1/current.json?key=%s&q=%s";

    public WeatherApiClient(RestTemplate restTemplate, @Value("${weather.api.key}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    public Optional<WeatherApiResponse> getWeather(String city) {
        String url = String.format(BASE_URL, apiKey, city);
        WeatherApiResponse response = restTemplate.getForObject(url, WeatherApiResponse.class);
        return Optional.ofNullable(response);
    }
}