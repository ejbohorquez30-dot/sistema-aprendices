package com.sena.sistemaaprendices.dto;

public record CompetenciaResponse(Long id, String codigo, String nombre, String descripcion,
                                  Integer duracionHoras, String tipo, String estado) {
}
