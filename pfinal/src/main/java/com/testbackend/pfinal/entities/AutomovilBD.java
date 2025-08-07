package com.testbackend.pfinal.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
// import lombok.AllArgsConstructor;
// import lombok.Data;
// import lombok.NoArgsConstructor;
@Entity
@Table(name = "automovil")
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
public class AutomovilBD 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String marca;
    private String modelo;
    private int año;
    private String transmision;
    private String combustible;
    private String color;

    public AutomovilBD() {
        // Default constructor for JPA
    }

    public AutomovilBD(String marca, String modelo, int año, String transmision, String combustible, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.transmision = transmision;
        this.combustible = combustible;
        this.color = color;
    }



    public Long getId() {
        return id;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public String getTransmision() {
        return transmision;
    }

    public String getCombustible() {
        return combustible;
    }

    public String getColor() {
        return color;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void setTransmision(String transmision) {
        this.transmision = transmision;
    }

    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }

    public void setColor(String color) {
        this.color = color;
    }

}