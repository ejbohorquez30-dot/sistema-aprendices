package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.DashboardEvaluaciones;
import com.sena.sistemaaprendices.dto.DashboardResumen;
import com.sena.sistemaaprendices.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final UsuarioRepository usuarios;
    private final AprendizRepository aprendices;
    private final InstructorRepository instructores;
    private final FichaRepository fichas;
    private final CompetenciaRepository competencias;
    private final EvaluacionRepository evaluaciones;

    public DashboardService(UsuarioRepository usuarios, AprendizRepository aprendices, InstructorRepository instructores,
                            FichaRepository fichas, CompetenciaRepository competencias, EvaluacionRepository evaluaciones) {
        this.usuarios = usuarios;
        this.aprendices = aprendices;
        this.instructores = instructores;
        this.fichas = fichas;
        this.competencias = competencias;
        this.evaluaciones = evaluaciones;
    }

    public DashboardResumen resumen() {
        return new DashboardResumen(
                usuarios.count(),
                aprendices.count(), aprendices.countByEstado("ACTIVO"),
                instructores.count(),
                fichas.count(), fichas.countByEstado("EN_EJECUCION"),
                competencias.count(),
                evaluaciones.count());
    }

    public DashboardEvaluaciones evaluaciones() {
        long total = evaluaciones.count();
        long aprobadas = evaluaciones.countByResultado("APROBADO");
        long noAprobadas = evaluaciones.countByResultado("NO_APROBADO");
        Double promedio = evaluaciones.promedioGeneral();
        double prom = promedio == null ? 0.0 : Math.round(promedio * 100.0) / 100.0;
        double porcentaje = total == 0 ? 0.0 : Math.round(aprobadas * 10000.0 / total) / 100.0;
        return new DashboardEvaluaciones(total, aprobadas, noAprobadas, prom, porcentaje,
                EvaluacionService.NOTA_MINIMA_APROBATORIA.doubleValue());
    }
}
