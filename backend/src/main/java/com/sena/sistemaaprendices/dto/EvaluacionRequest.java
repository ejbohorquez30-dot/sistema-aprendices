package com.sena.sistemaaprendices.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EvaluacionRequest(
        @NotNull(message = "El aprendiz es obligatorio") Long aprendizId,
        @NotNull(message = "La competencia es obligatoria") Long competenciaId,
        @NotNull(message = "El instructor evaluador es obligatorio") Long instructorId,
        @NotNull(message = "La fecha es obligatoria") @PastOrPresent(message = "La fecha no puede ser futura") LocalDate fechaEvaluacion,
        @NotNull(message = "La calificación es obligatoria")
        @DecimalMin(value = "0.0", message = "La calificación mínima es 0.0")
        @DecimalMax(value = "5.0", message = "La calificación máxima es 5.0") BigDecimal calificacion,
        @Size(max = 500, message = "Máximo 500 caracteres") String observaciones) {
}
