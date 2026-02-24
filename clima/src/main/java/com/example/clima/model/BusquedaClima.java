package com.example.clima.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "climas")
public class BusquedaClima {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ciudad;
    private Double temperatura;
    private String descripcion;
    private Integer humedad;
    private LocalDateTime fechaConsulta;

    public BusquedaClima(){}

    public BusquedaClima(String ciudad, Double temperatura, String descripcion,
                         Integer humedad){
        this.ciudad = ciudad;
        this.temperatura = temperatura;
        this.descripcion = descripcion;
        this.humedad = humedad;
        this.fechaConsulta = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(Double temperatura) {
        this.temperatura = temperatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getHumedad() {
        return humedad;
    }

    public void setHumedad(Integer humedad) {
        this.humedad = humedad;
    }

    public LocalDateTime getFechaConsulta() {
        return fechaConsulta;
    }

    public void setFechaConsulta(LocalDateTime fechaConsulta) {
        this.fechaConsulta = fechaConsulta;
    }
}
