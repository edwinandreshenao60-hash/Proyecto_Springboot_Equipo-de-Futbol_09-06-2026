package com.equipo.futbol.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "entrenamientos")
@Data
public class Entrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private Jugador jugador;

    @Column(name = "numero_entrenamiento")
    private Integer numeroEntrenamiento;

    @Column(name = "potencia_tiro")
    private Double potenciaTiro;

    @Column(name = "velocidad")
    private Double velocidad;

    @Column(name = "pases_efectivos")
    private Integer pasesEfectivos;

    @Column(name = "puntaje")
    private Double puntaje;
}