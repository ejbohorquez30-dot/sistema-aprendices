package com.sena.sistemaaprendices.exception;

import java.time.LocalDateTime;
import java.util.Map;

/** Formato único de error que devuelve la API. */
public record ErrorRespuesta(
        int estado,
        String error,
        String mensaje,
        Map<String, String> campos,
        String ruta,
        LocalDateTime fecha) {
}
