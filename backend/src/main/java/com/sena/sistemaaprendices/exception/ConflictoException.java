package com.sena.sistemaaprendices.exception;

/** Se lanza cuando hay duplicados o la operación choca con el estado actual (HTTP 409). */
public class ConflictoException extends RuntimeException {
    public ConflictoException(String mensaje) {
        super(mensaje);
    }
}
