package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.AprendizRequest;
import com.sena.sistemaaprendices.dto.AprendizResponse;
import com.sena.sistemaaprendices.exception.ConflictoException;
import com.sena.sistemaaprendices.exception.RecursoNoEncontradoException;
import com.sena.sistemaaprendices.model.Aprendiz;
import com.sena.sistemaaprendices.model.Ficha;
import com.sena.sistemaaprendices.model.TipoDocumento;
import com.sena.sistemaaprendices.repository.AprendizRepository;
import com.sena.sistemaaprendices.repository.FichaRepository;
import com.sena.sistemaaprendices.repository.TipoDocumentoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AprendizService {

    private final AprendizRepository repo;
    private final TipoDocumentoRepository tipos;
    private final FichaRepository fichas;

    public AprendizService(AprendizRepository repo, TipoDocumentoRepository tipos, FichaRepository fichas) {
        this.repo = repo;
        this.tipos = tipos;
        this.fichas = fichas;
    }

    public List<AprendizResponse> listar() {
        return repo.findAll(Sort.by("id")).stream().map(Mapeador::aprendiz).toList();
    }

    public AprendizResponse obtener(Long id) {
        return Mapeador.aprendiz(buscar(id));
    }

    public List<AprendizResponse> listarPorFicha(Long fichaId) {
        if (!fichas.existsById(fichaId)) {
            throw new RecursoNoEncontradoException("Ficha", fichaId);
        }
        return repo.findByFichaId(fichaId).stream().map(Mapeador::aprendiz).toList();
    }

    @Transactional
    public AprendizResponse crear(AprendizRequest req) {
        validarUnicos(req, 0L);
        Aprendiz a = new Aprendiz();
        aplicar(a, req);
        return Mapeador.aprendiz(repo.saveAndFlush(a));
    }

    @Transactional
    public AprendizResponse actualizar(Long id, AprendizRequest req) {
        Aprendiz a = buscar(id);
        validarUnicos(req, id);
        aplicar(a, req);
        return Mapeador.aprendiz(repo.saveAndFlush(a));
    }

    @Transactional
    public void eliminar(Long id) {
        repo.delete(buscar(id));
        repo.flush(); // si tiene evaluaciones, la BD lo rechaza y el manejador responde 409
    }

    private Aprendiz buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Aprendiz", id));
    }

    private void validarUnicos(AprendizRequest req, Long idActual) {
        if (repo.existsByCorreoIgnoreCaseAndIdNot(req.correo().trim(), idActual)) {
            throw new ConflictoException("Ya existe un aprendiz con el correo " + req.correo());
        }
        if (repo.existsByTipoDocumentoIdAndNumeroDocumentoAndIdNot(req.tipoDocumentoId(), req.numeroDocumento().trim(), idActual)) {
            throw new ConflictoException("Ya existe un aprendiz con ese tipo y número de documento");
        }
    }

    private void aplicar(Aprendiz a, AprendizRequest req) {
        TipoDocumento tipo = tipos.findById(req.tipoDocumentoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Tipo de documento", req.tipoDocumentoId()));

        Ficha ficha = null;
        if (req.fichaId() != null) {
            ficha = fichas.findById(req.fichaId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Ficha", req.fichaId()));
            boolean yaEstabaEnEstaFicha = a.getFicha() != null && a.getFicha().getId().equals(ficha.getId());
            if (!yaEstabaEnEstaFicha && repo.countByFichaId(ficha.getId()) >= ficha.getCupoMaximo()) {
                throw new ConflictoException("La ficha " + ficha.getNumeroFicha() + " ya alcanzó su cupo máximo (" + ficha.getCupoMaximo() + ")");
            }
        }

        a.setNombres(req.nombres().trim());
        a.setApellidos(req.apellidos().trim());
        a.setCorreo(req.correo().trim().toLowerCase());
        a.setTipoDocumento(tipo);
        a.setNumeroDocumento(req.numeroDocumento().trim());
        a.setTelefono(req.telefono() == null || req.telefono().isBlank() ? null : req.telefono().trim());
        a.setFechaNacimiento(req.fechaNacimiento());
        a.setDireccion(req.direccion() == null || req.direccion().isBlank() ? null : req.direccion().trim());
        a.setFicha(ficha);
        a.setEstado(req.estado() == null ? "ACTIVO" : req.estado());
    }
}
