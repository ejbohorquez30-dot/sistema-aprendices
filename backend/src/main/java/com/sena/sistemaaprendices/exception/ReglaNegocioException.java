package com.sena.sistemaaprendices.exception;

/** Se lanza cuando se incumple una regla de negocio (HTTP 400). */
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
