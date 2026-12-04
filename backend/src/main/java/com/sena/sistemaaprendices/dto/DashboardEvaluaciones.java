package com.sena.sistemaaprendices.dto;

public record DashboardEvaluaciones(long totalEvaluaciones, long aprobadas, long noAprobadas,
                                    double promedioCalificacion, double porcentajeAprobacion,
                                    double notaMinimaAprobatoria) {
}
