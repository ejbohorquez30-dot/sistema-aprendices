package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.CompetenciaResponse;
import com.sena.sistemaaprendices.dto.FichaRequest;
import com.sena.sistemaaprendices.dto.FichaResponse;
import com.sena.sistemaaprendices.exception.ConflictoException;
import com.sena.sistemaaprendices.exception.RecursoNoEncontradoException;
import com.sena.sistemaaprendices.exception.ReglaNegocioException;
import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.model.Ficha;
import com.sena.sistemaaprendices.model.Instructor;
import com.sena.sistemaaprendices.model.ProgramaFormacion;
import com.sena.sistemaaprendices.repository.*;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class FichaService {

    private final FichaRepository repo;
    private final ProgramaFormacionRepository programas;
    private final InstructorRepository instructores;
    private final CompetenciaRepository competencias;
    private final AprendizRepository aprendices;

    public FichaService(FichaRepository repo, ProgramaFormacionRepository programas, InstructorRepository instructores,
                        CompetenciaRepository competencias, AprendizRepository aprendices) {
        this.repo = repo;
        this.programas = programas;
        this.instructores = instructores;
        this.competencias = competencias;
        this.aprendices = aprendices;
    }

    public List<FichaResponse> listar() {
        return repo.findAll(Sort.by("id")).stream().map(this::aRespuesta).toList();
    }

    public FichaResponse obtener(Long id) {
        return aRespuesta(buscar(id));
    }

    @Transactional
    public FichaResponse crear(FichaRequest req) {
        validar(req, 0L);
        Ficha f = new Ficha();
        aplicar(f, req);
        return aRespuesta(repo.saveAndFlush(f));
    }

    @Transactional
    public FichaResponse actualizar(Long id, FichaRequest req) {
        Ficha f = buscar(id);
        validar(req, id);
        long inscritos = aprendices.countByFichaId(id);
        int nuevoCupo = req.cupoMaximo() == null ? 30 : req.cupoMaximo();
        if (nuevoCupo < inscritos) {
            throw new ConflictoException("El cupo no puede ser menor a los aprendices ya asociados (" + inscritos + ")");
        }
        aplicar(f, req);
        return aRespuesta(repo.saveAndFlush(f));
    }

    @Transactional
    public void eliminar(Long id) {
        Ficha f = buscar(id);
        if (aprendices.countByFichaId(id) > 0) {
            throw new ConflictoException("No se puede eliminar: la ficha tiene aprendices asociados");
        }
        repo.delete(f);
        repo.flush();
    }

    // ----- competencias de la ficha (relación N:M) -----

    public List<CompetenciaResponse> competenciasDeFicha(Long id) {
        return buscar(id).getCompetencias().stream()
                .sorted(Comparator.comparing(Competencia::getId))
                .map(Mapeador::competencia).toList();
    }

    @Transactional
    public List<CompetenciaResponse> asociarCompetencia(Long fichaId, Long competenciaId) {
        Ficha f = buscar(fichaId);
        Competencia c = competencias.findById(competenciaId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Competencia", competenciaId));
        if (!f.getCompetencias().add(c)) {
            throw new ConflictoException("La competencia ya está asociada a esta ficha");
        }
        repo.saveAndFlush(f);
        return competenciasDeFicha(fichaId);
    }

    @Transactional
    public List<CompetenciaResponse> quitarCompetencia(Long fichaId, Long competenciaId) {
        Ficha f = buscar(fichaId);
        boolean quitada = f.getCompetencias().removeIf(c -> c.getId().equals(competenciaId));
        if (!quitada) {
            throw new ReglaNegocioException("La competencia " + competenciaId + " no está asociada a la ficha " + fichaId);
        }
        repo.saveAndFlush(f);
        return competenciasDeFicha(fichaId);
    }

    // ----- privados -----

    private Ficha buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Ficha", id));
    }

    private FichaResponse aRespuesta(Ficha f) {
        return Mapeador.ficha(f, aprendices.countByFichaId(f.getId()));
    }

    private void validar(FichaRequest req, Long idActual) {
        if (!req.fechaFin().isAfter(req.fechaInicio())) {
            throw new ReglaNegocioException("La fecha de finalización debe ser posterior a la fecha de inicio");
        }
        if (repo.existsByNumeroFichaAndIdNot(req.numeroFicha().trim(), idActual)) {
            throw new ConflictoException("Ya existe una ficha con el número " + req.numeroFicha());
        }
    }

    private void aplicar(Ficha f, FichaRequest req) {
        ProgramaFormacion programa = programas.findById(req.programaId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Programa de formación", req.programaId()));
        Instructor lider = null;
        if (req.instructorLiderId() != null) {
            lider = instructores.findById(req.instructorLiderId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Instructor", req.instructorLiderId()));
        }
        f.setNumeroFicha(req.numeroFicha().trim());
        f.setPrograma(programa);
        f.setInstructorLider(lider);
        f.setFechaInicio(req.fechaInicio());
        f.setFechaFin(req.fechaFin());
        f.setJornada(req.jornada());
        f.setModalidad(req.modalidad() == null ? "PRESENCIAL" : req.modalidad());
        f.setCupoMaximo(req.cupoMaximo() == null ? 30 : req.cupoMaximo());
        f.setEstado(req.estado() == null ? "PLANEADA" : req.estado());
    }
}
