package com.example.clima.repository;

import com.example.clima.model.BusquedaClima;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BusauqedaClimaRepository extends JpaRepository<BusquedaClima, Long> {
    public List<BusquedaClima> findByCiudad(String ciudad);
}
