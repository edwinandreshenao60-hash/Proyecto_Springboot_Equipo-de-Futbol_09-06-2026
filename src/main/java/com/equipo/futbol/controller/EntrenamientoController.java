package com.equipo.futbol.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.equipo.futbol.dto.EntrenamientoRequestDTO;
import com.equipo.futbol.dto.HttpGlobalResponse;
import com.equipo.futbol.dto.JugadorResponseDTO;
import com.equipo.futbol.service.EntrenamientoService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/entrenamientos")
@RequiredArgsConstructor
public class EntrenamientoController {

    private final EntrenamientoService entrenamientoService;

    @PostMapping("/guardar")
    public ResponseEntity<HttpGlobalResponse<String>> guardarEntrenamiento(
            @RequestBody EntrenamientoRequestDTO request) {

        try {
            HttpGlobalResponse<String> response = entrenamientoService.guardarEntrenamiento(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            HttpGlobalResponse<String> errorResponse = new HttpGlobalResponse<>();
            errorResponse.setMensaje("Ocurrió un error al guardar el entrenamiento");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    @GetMapping("/titulares")
    public ResponseEntity<HttpGlobalResponse<List<JugadorResponseDTO>>> obtenerTitulares() {

        try {
            HttpGlobalResponse<List<JugadorResponseDTO>> response = entrenamientoService.obtenerTitulares();
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (Exception e) {
            e.printStackTrace();
            HttpGlobalResponse<List<JugadorResponseDTO>> errorResponse = new HttpGlobalResponse<>();
            errorResponse.setMensaje("Ocurrió un error al obtener los titulares");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }
}