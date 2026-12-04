package com.sena.sistemaaprendices.dto;

import java.time.LocalDate;

public record FichaResponse(Long id, String numeroFicha, Long programaId, String programaNombre,
                            Long instructorLiderId, String instructorLiderNombre,
                            LocalDate fechaInicio, LocalDate fechaFin, String jornada, String modalidad,
                            Integer cupoMaximo, long totalAprendices, String estado) {
}
