package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.EvaluacionRequest;
import com.sena.sistemaaprendices.dto.EvaluacionResponse;
import com.sena.sistemaaprendices.exception.RecursoNoEncontradoException;
import com.sena.sistemaaprendices.exception.ReglaNegocioException;
import com.sena.sistemaaprendices.model.Aprendiz;
import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.model.Evaluacion;
import com.sena.sistemaaprendices.model.Instructor;
import com.sena.sistemaaprendices.repository.AprendizRepository;
import com.sena.sistemaaprendices.repository.CompetenciaRepository;
import com.sena.sistemaaprendices.repository.EvaluacionRepository;
import com.sena.sistemaaprendices.repository.InstructorRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class EvaluacionService {

    /** Regla de la guía: escala 0.0 a 5.0, aprueba con 3.0 o más. */
    public static final BigDecimal NOTA_MINIMA_APROBATORIA = new BigDecimal("3.0");

    private final EvaluacionRepository repo;
    private final AprendizRepository aprendices;
    private final CompetenciaRepository competencias;
    private final InstructorRepository instructores;

    public EvaluacionService(EvaluacionRepository repo, AprendizRepository aprendices,
                             CompetenciaRepository competencias, InstructorRepository instructores) {
        this.repo = repo;
        this.aprendices = aprendices;
        this.competencias = competencias;
        this.instructores = instructores;
    }

    public List<EvaluacionResponse> listar() {
        return repo.findAll(Sort.by("id")).stream().map(Mapeador::evaluacion).toList();
    }

    public EvaluacionResponse obtener(Long id) {
        return Mapeador.evaluacion(buscar(id));
    }

    public List<EvaluacionResponse> listarPorAprendiz(Long aprendizId) {
        if (!aprendices.existsById(aprendizId)) {
            throw new RecursoNoEncontradoException("Aprendiz", aprendizId);
        }
        return repo.findByAprendizId(aprendizId).stream().map(Mapeador::evaluacion).toList();
    }

    public List<EvaluacionResponse> listarPorCompetencia(Long competenciaId) {
        if (!competencias.existsById(competenciaId)) {
            throw new RecursoNoEncontradoException("Competencia", competenciaId);
        }
        return repo.findByCompetenciaId(competenciaId).stream().map(Mapeador::evaluacion).toList();
    }

    @Transactional
    public EvaluacionResponse crear(EvaluacionRequest req) {
        Evaluacion e = new Evaluacion();
        aplicar(e, req);
        return Mapeador.evaluacion(repo.saveAndFlush(e));
    }

    @Transactional
    public EvaluacionResponse actualizar(Long id, EvaluacionRequest req) {
        Evaluacion e = buscar(id);
        aplicar(e, req);
        return Mapeador.evaluacion(repo.saveAndFlush(e));
    }

    @Transactional
    public void eliminar(Long id) {
        repo.delete(buscar(id));
        repo.flush();
    }

    private Evaluacion buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Evaluación", id));
    }

    private void aplicar(Evaluacion e, EvaluacionRequest req) {
        Aprendiz aprendiz = aprendices.findById(req.aprendizId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Aprendiz", req.aprendizId()));
        Competencia competencia = competencias.findById(req.competenciaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Competencia", req.competenciaId()));
        Instructor instructor = instructores.findById(req.instructorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Instructor", req.instructorId()));

        if ("RETIRADO".equals(aprendiz.getEstado()) || "INACTIVO".equals(aprendiz.getEstado())) {
            throw new ReglaNegocioException("No se puede evaluar a un aprendiz con estado " + aprendiz.getEstado());
        }

        BigDecimal nota = req.calificacion().setScale(1, RoundingMode.HALF_UP);

        e.setAprendiz(aprendiz);
        e.setCompetencia(competencia);
        e.setInstructor(instructor);
        e.setFechaEvaluacion(req.fechaEvaluacion());
        e.setCalificacion(nota);
        e.setObservaciones(req.observaciones() == null || req.observaciones().isBlank() ? null : req.observaciones().trim());
        // El resultado se calcula en el servidor: el cliente no puede enviarlo.
        e.setResultado(nota.compareTo(NOTA_MINIMA_APROBATORIA) >= 0 ? "APROBADO" : "NO_APROBADO");
    }
}
