package com.example.clima.service;

import com.example.clima.dto.ClimaResponseDTO;
import com.example.clima.model.BusquedaClima;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClimaApiService {
    @Autowired
    private RestTemplate restTemplate;

    private final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    private final String API_KEY = "2c67f1d35ee214824570fb0aeb723115";

    public ClimaResponseDTO consultarClima(String ciudad){
        String url = BASE_URL + "?q=" + ciudad + "&appid=" + API_KEY + "&units=metric&lang=es";
        try{
            return restTemplate.getForObject(url, ClimaResponseDTO.class);
        }catch (Exception e){
            System.out.println("Ha ocurrido un error: " + e.getMessage());
        }
        return null;
    }

}
