package com.testbackend.pfinal.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Automovil {
    private String marca;
    private String modelo;
    private int año;
    private String transmision;
    private String combustible;
    private String color;
}



