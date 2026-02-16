package com.example.weather.service;

import com.example.weather.model.PincodeLocation;
import com.example.weather.model.WeatherInfo;
import com.example.weather.repository.PincodeRepository;
import com.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class WeatherService {

    @Value("${openweather.api.key:dummy}")
    private String apiKey;   // default = dummy

    @Autowired
    private WeatherRepository weatherRepository;

    @Autowired
    private PincodeRepository locationRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherInfo getWeather(String pincode, LocalDate date) {

        // 1. Check DB first (CACHE)
        Optional<WeatherInfo> existing =
                weatherRepository.findByPincodeAndDate(pincode, date);

        if (existing.isPresent()) {
            existing.get().setSource("DATABASE");
            return existing.get();
        }

        // 2. Get lat/long
        PincodeLocation location = locationRepository
                .findByPincode(pincode)
                .orElseGet(() -> {
                    PincodeLocation loc = new PincodeLocation();
                    loc.setPincode(pincode);
                    loc.setLatitude(18.5204);   // Pune dummy
                    loc.setLongitude(73.8567);
                    return locationRepository.save(loc);
                });

        // 3. If no real API key → use dummy
        if (apiKey.equals("dummy")) {
            WeatherInfo info = new WeatherInfo();
            info.setPincode(pincode);
            info.setDate(date);
            info.setTemperature(30.0);
            info.setHumidity(70);
            info.setDescription("Dummy Weather");
            info.setSource("DUMMY_API");
            return weatherRepository.save(info);
        }

        // 4. Call OpenWeather (real)
        String url = "https://api.openweathermap.org/data/2.5/weather"
                + "?lat=" + location.getLatitude()
                + "&lon=" + location.getLongitude()
                + "&appid=" + apiKey
                + "&units=metric";

        Map response = restTemplate.getForObject(url, Map.class);

        Map main = (Map) response.get("main");
        List weatherArr = (List) response.get("weather");
        Map weather = (Map) weatherArr.get(0);

        WeatherInfo info = new WeatherInfo();
        info.setPincode(pincode);
        info.setDate(date);
        info.setTemperature(((Number) main.get("temp")).doubleValue());
        info.setHumidity(((Number) main.get("humidity")).intValue());
        info.setDescription((String) weather.get("description"));
        info.setSource("OPEN_WEATHER");

        return weatherRepository.save(info);
    }
}
