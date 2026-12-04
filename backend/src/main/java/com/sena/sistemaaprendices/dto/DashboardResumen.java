package com.sena.sistemaaprendices.dto;

public record DashboardResumen(long totalUsuarios, long totalAprendices, long aprendicesActivos, long totalInstructores,
                               long totalFichas, long fichasEnEjecucion, long totalCompetencias, long totalEvaluaciones) {
}
