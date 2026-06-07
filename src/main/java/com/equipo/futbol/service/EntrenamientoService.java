package com.equipo.futbol.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.equipo.futbol.dto.EntrenamientoRequestDTO;
import com.equipo.futbol.dto.HttpGlobalResponse;
import com.equipo.futbol.dto.JugadorRequestDTO;
import com.equipo.futbol.dto.JugadorResponseDTO;
import com.equipo.futbol.entity.Entrenamiento;
import com.equipo.futbol.entity.Jugador;
import com.equipo.futbol.repository.EntrenamientoRepository;
import com.equipo.futbol.repository.JugadorRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EntrenamientoService {

    private final EntrenamientoRepository entrenamientoRepository;
    private final JugadorRepository jugadorRepository;

    public HttpGlobalResponse<String> guardarEntrenamiento(EntrenamientoRequestDTO request) {

        HttpGlobalResponse<String> response = new HttpGlobalResponse<>();

        for (JugadorRequestDTO jugadorRequest : request.getJugadores()) {

            Optional<Jugador> jugadorEncontrado = jugadorRepository.findByNombre(jugadorRequest.getNombre());

            Jugador jugador;

            if (jugadorEncontrado.isEmpty()) {
                jugador = new Jugador();
                jugador.setNombre(jugadorRequest.getNombre());
                jugadorRepository.save(jugador);
            } else {
                jugador = jugadorEncontrado.get();
            }

            double puntaje = (jugadorRequest.getPotenciaTiro() * 0.20)
                           + (jugadorRequest.getVelocidad() * 0.30)
                           + (jugadorRequest.getPasesEfectivos() * 0.50);

            Entrenamiento entrenamiento = new Entrenamiento();
            entrenamiento.setJugador(jugador);
            entrenamiento.setNumeroEntrenamiento(request.getNumeroEntrenamiento());
            entrenamiento.setPotenciaTiro(jugadorRequest.getPotenciaTiro());
            entrenamiento.setVelocidad(jugadorRequest.getVelocidad());
            entrenamiento.setPasesEfectivos(jugadorRequest.getPasesEfectivos());
            entrenamiento.setPuntaje(puntaje);

            entrenamientoRepository.save(entrenamiento);
        }

        response.setMensaje("Entrenamiento número " + request.getNumeroEntrenamiento() + " guardado correctamente");
        return response;
    }

    public HttpGlobalResponse<List<JugadorResponseDTO>> obtenerTitulares() {

        HttpGlobalResponse<List<JugadorResponseDTO>> response = new HttpGlobalResponse<>();

        long totalEntrenamientos = entrenamientoRepository.countDistinctByNumeroEntrenamiento();

        if (totalEntrenamientos < 3) {
            response.setMensaje("No hay suficiente información. Se necesitan 3 entrenamientos y solo hay " + totalEntrenamientos);
            return response;
        }

        List<Jugador> todosLosJugadores = jugadorRepository.findAll();

        List<JugadorResponseDTO> resultados = new ArrayList<>();

        for (Jugador jugador : todosLosJugadores) {

            List<Entrenamiento> entrenamientosDelJugador = entrenamientoRepository.findByJugador(jugador);

            double sumaPuntajes = 0;
            for (Entrenamiento entrenamiento : entrenamientosDelJugador) {
                sumaPuntajes = sumaPuntajes + entrenamiento.getPuntaje();
            }

            double promedio = sumaPuntajes / entrenamientosDelJugador.size();

            JugadorResponseDTO jugadorResponse = new JugadorResponseDTO();
            jugadorResponse.setNombre(jugador.getNombre());
            jugadorResponse.setPuntajePromedio(promedio);

            resultados.add(jugadorResponse);
        }

        resultados.sort(Comparator.comparingDouble(JugadorResponseDTO::getPuntajePromedio).reversed());

        List<JugadorResponseDTO> titulares = new ArrayList<>();
        for (int i = 0; i < 5 && i < resultados.size(); i++) {
            titulares.add(resultados.get(i));
        }

        response.setMensaje("Equipo titular generado correctamente");
        response.setData(titulares);
        return response;
    }
}