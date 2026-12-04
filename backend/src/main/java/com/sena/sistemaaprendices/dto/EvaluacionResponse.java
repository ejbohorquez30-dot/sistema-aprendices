package com.sena.sistemaaprendices.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EvaluacionResponse(Long id, Long aprendizId, String aprendizNombre, Long competenciaId,
                                 String competenciaNombre, Long instructorId, String instructorNombre,
                                 LocalDate fechaEvaluacion, BigDecimal calificacion, String observaciones,
                                 String resultado) {
}
