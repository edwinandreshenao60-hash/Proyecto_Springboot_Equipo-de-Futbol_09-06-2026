package com.equipo.futbol.dto;

import java.util.List;
import lombok.Data;

@Data
public class EntrenamientoRequestDTO {

    private Integer numeroEntrenamiento;
    private List<JugadorRequestDTO> jugadores;
}