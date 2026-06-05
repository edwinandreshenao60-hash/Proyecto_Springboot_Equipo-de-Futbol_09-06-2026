package com.equipo.futbol.dto;

import lombok.Data;

@Data
public class JugadorRequestDTO {

    private String nombre;
    private Double potenciaTiro;
    private Double velocidad;
    private Integer pasesEfectivos;
}