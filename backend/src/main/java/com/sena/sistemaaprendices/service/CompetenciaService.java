package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.CompetenciaRequest;
import com.sena.sistemaaprendices.dto.CompetenciaResponse;
import com.sena.sistemaaprendices.dto.FichaResponse;
import com.sena.sistemaaprendices.exception.ConflictoException;
import com.sena.sistemaaprendices.exception.RecursoNoEncontradoException;
import com.sena.sistemaaprendices.model.Competencia;
import com.sena.sistemaaprendices.repository.AprendizRepository;
import com.sena.sistemaaprendices.repository.CompetenciaRepository;
import com.sena.sistemaaprendices.repository.FichaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CompetenciaService {

    private final CompetenciaRepository repo;
    private final FichaRepository fichas;
    private final AprendizRepository aprendices;

    public CompetenciaService(CompetenciaRepository repo, FichaRepository fichas, AprendizRepository aprendices) {
        this.repo = repo;
        this.fichas = fichas;
        this.aprendices = aprendices;
    }

    public List<CompetenciaResponse> listar() {
        return repo.findAll(Sort.by("id")).stream().map(Mapeador::competencia).toList();
    }

    public CompetenciaResponse obtener(Long id) {
        return Mapeador.competencia(buscar(id));
    }

    /** Fichas que desarrollan esta competencia. */
    public List<FichaResponse> fichasRelacionadas(Long id) {
        buscar(id);
        return fichas.findByCompetenciasId(id).stream()
                .map(f -> Mapeador.ficha(f, aprendices.countByFichaId(f.getId()))).toList();
    }

    @Transactional
    public CompetenciaResponse crear(CompetenciaRequest req) {
        validarUnico(req, 0L);
        Competencia c = new Competencia();
        aplicar(c, req);
        return Mapeador.competencia(repo.saveAndFlush(c));
    }

    @Transactional
    public CompetenciaResponse actualizar(Long id, CompetenciaRequest req) {
        Competencia c = buscar(id);
        validarUnico(req, id);
        aplicar(c, req);
        return Mapeador.competencia(repo.saveAndFlush(c));
    }

    @Transactional
    public void eliminar(Long id) {
        Competencia c = buscar(id);
        if (!fichas.findByCompetenciasId(id).isEmpty()) {
            throw new ConflictoException("No se puede eliminar: la competencia está asociada a una o más fichas");
        }
        repo.delete(c);
        repo.flush(); // si tiene evaluaciones, la BD lo rechaza y el manejador responde 409
    }

    private Competencia buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Competencia", id));
    }

    private void validarUnico(CompetenciaRequest req, Long idActual) {
        if (repo.existsByCodigoAndIdNot(req.codigo().trim(), idActual)) {
            throw new ConflictoException("Ya existe una competencia con el código " + req.codigo());
        }
    }

    private void aplicar(Competencia c, CompetenciaRequest req) {
        c.setCodigo(req.codigo().trim());
        c.setNombre(req.nombre().trim());
        c.setDescripcion(req.descripcion() == null || req.descripcion().isBlank() ? null : req.descripcion().trim());
        c.setDuracionHoras(req.duracionHoras());
        c.setTipo(req.tipo() == null ? "TECNICA" : req.tipo());
        c.setEstado(req.estado() == null ? "ACTIVO" : req.estado());
    }
}
