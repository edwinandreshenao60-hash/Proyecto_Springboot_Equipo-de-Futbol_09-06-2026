package com.equipo.futbol.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.equipo.futbol.entity.Entrenamiento;
import com.equipo.futbol.entity.Jugador;

@Repository
public interface EntrenamientoRepository extends JpaRepository<Entrenamiento, Long> {

    long countDistinctByNumeroEntrenamiento();

    List<Entrenamiento> findByJugador(Jugador jugador);
}
