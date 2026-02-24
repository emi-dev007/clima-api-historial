package com.example.clima.service;

import com.example.clima.dto.ClimaResponseDTO;
import com.example.clima.dto.MainDTO;
import com.example.clima.dto.WeatherDTO;
import com.example.clima.model.BusquedaClima;
import com.example.clima.repository.BusauqedaClimaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BusquedaService {
    @Autowired
    private BusauqedaClimaRepository repository;

    public BusquedaClima guardarBusqueda(ClimaResponseDTO dto){
        BusquedaClima busquedaClima = new BusquedaClima();
        busquedaClima.setCiudad(dto.getName());
        busquedaClima.setDescripcion(dto.getWeather().getFirst().getDescription());
        busquedaClima.setHumedad(dto.getMain().getHumidity());
        busquedaClima.setTemperatura(dto.getMain().getTemp());
        busquedaClima.setFechaConsulta(LocalDateTime.now());

        return repository.save(busquedaClima);
    }

    public List<BusquedaClima> listarHitorial(){
        return repository.findAll();
    }

    public List<BusquedaClima> buscarPorCiudad(String ciudad){
        return repository.findByCiudad(ciudad);
    }
}
