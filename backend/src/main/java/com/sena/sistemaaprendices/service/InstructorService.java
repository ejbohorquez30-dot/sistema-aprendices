package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.FichaResponse;
import com.sena.sistemaaprendices.dto.InstructorRequest;
import com.sena.sistemaaprendices.dto.InstructorResponse;
import com.sena.sistemaaprendices.exception.ConflictoException;
import com.sena.sistemaaprendices.exception.RecursoNoEncontradoException;
import com.sena.sistemaaprendices.model.Instructor;
import com.sena.sistemaaprendices.model.TipoDocumento;
import com.sena.sistemaaprendices.repository.AprendizRepository;
import com.sena.sistemaaprendices.repository.FichaRepository;
import com.sena.sistemaaprendices.repository.InstructorRepository;
import com.sena.sistemaaprendices.repository.TipoDocumentoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class InstructorService {

    private final InstructorRepository repo;
    private final TipoDocumentoRepository tipos;
    private final FichaRepository fichas;
    private final AprendizRepository aprendices;

    public InstructorService(InstructorRepository repo, TipoDocumentoRepository tipos,
                             FichaRepository fichas, AprendizRepository aprendices) {
        this.repo = repo;
        this.tipos = tipos;
        this.fichas = fichas;
        this.aprendices = aprendices;
    }

    public List<InstructorResponse> listar() {
        return repo.findAll(Sort.by("id")).stream().map(Mapeador::instructor).toList();
    }

    public InstructorResponse obtener(Long id) {
        return Mapeador.instructor(buscar(id));
    }

    /** Fichas de las que el instructor es responsable (instructor líder). */
    public List<FichaResponse> fichasAsignadas(Long id) {
        buscar(id);
        return fichas.findByInstructorLiderId(id).stream()
                .map(f -> Mapeador.ficha(f, aprendices.countByFichaId(f.getId()))).toList();
    }

    @Transactional
    public InstructorResponse crear(InstructorRequest req) {
        validarUnicos(req, 0L);
        Instructor i = new Instructor();
        aplicar(i, req);
        return Mapeador.instructor(repo.saveAndFlush(i));
    }

    @Transactional
    public InstructorResponse actualizar(Long id, InstructorRequest req) {
        Instructor i = buscar(id);
        validarUnicos(req, id);
        aplicar(i, req);
        return Mapeador.instructor(repo.saveAndFlush(i));
    }

    @Transactional
    public void eliminar(Long id) {
        Instructor i = buscar(id);
        if (!fichas.findByInstructorLiderId(id).isEmpty()) {
            throw new ConflictoException("No se puede eliminar: el instructor es responsable de una o más fichas");
        }
        repo.delete(i);
        repo.flush();
    }

    private Instructor buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Instructor", id));
    }

    private void validarUnicos(InstructorRequest req, Long idActual) {
        if (repo.existsByCorreoIgnoreCaseAndIdNot(req.correo().trim(), idActual)) {
            throw new ConflictoException("Ya existe un instructor con el correo " + req.correo());
        }
        if (repo.existsByTipoDocumentoIdAndNumeroDocumentoAndIdNot(req.tipoDocumentoId(), req.numeroDocumento().trim(), idActual)) {
            throw new ConflictoException("Ya existe un instructor con ese tipo y número de documento");
        }
    }

    private void aplicar(Instructor i, InstructorRequest req) {
        TipoDocumento tipo = tipos.findById(req.tipoDocumentoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Tipo de documento", req.tipoDocumentoId()));
        i.setNombres(req.nombres().trim());
        i.setApellidos(req.apellidos().trim());
        i.setCorreo(req.correo().trim().toLowerCase());
        i.setTipoDocumento(tipo);
        i.setNumeroDocumento(req.numeroDocumento().trim());
        i.setTelefono(req.telefono() == null || req.telefono().isBlank() ? null : req.telefono().trim());
        i.setEspecialidad(req.especialidad().trim());
        i.setTipoVinculacion(req.tipoVinculacion() == null ? "CONTRATISTA" : req.tipoVinculacion());
        i.setEstado(req.estado() == null ? "ACTIVO" : req.estado());
    }
}
