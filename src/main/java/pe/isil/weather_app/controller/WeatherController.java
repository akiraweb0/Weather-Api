package pe.isil.weather_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import pe.isil.weather_app.service.WeatherService;

import java.util.List;

@Controller
public class WeatherController {

    private WeatherService service;

    public WeatherController(WeatherService service){
        this.service = service;
    }

    @GetMapping("")
    public String index(Model model) {

        var serviceResult = service.getCurrentWeather();
        model.addAttribute("weatherData", serviceResult);
        return "index";
    }

@PostMapping("/search")
public String search(@RequestParam("city") String city, Model model) {
    try {
        var weatherData = service.getWeatherForCity(city);
        if (weatherData != null) {
            model.addAttribute("weatherData", List.of(weatherData));
        } else {
            model.addAttribute("errorMessage", "No se pudo obtener el clima para la ciudad: " + city);
        }
    } catch (Exception e) {
        model.addAttribute("errorMessage", "Ocurrió un error al buscar el clima para: " + city);
        // Opcionalmente, puedes loguear el error para debugging
        System.err.println("Error al buscar el clima para " + city + ": " + e.getMessage());
    }
    
    return "index";
}

}
