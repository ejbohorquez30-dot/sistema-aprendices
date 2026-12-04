package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.UsuarioRequest;
import com.sena.sistemaaprendices.dto.UsuarioResponse;
import com.sena.sistemaaprendices.exception.ConflictoException;
import com.sena.sistemaaprendices.exception.RecursoNoEncontradoException;
import com.sena.sistemaaprendices.model.TipoDocumento;
import com.sena.sistemaaprendices.model.Usuario;
import com.sena.sistemaaprendices.repository.TipoDocumentoRepository;
import com.sena.sistemaaprendices.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class UsuarioService {

    private final UsuarioRepository repo;
    private final TipoDocumentoRepository tipos;

    public UsuarioService(UsuarioRepository repo, TipoDocumentoRepository tipos) {
        this.repo = repo;
        this.tipos = tipos;
    }

    public List<UsuarioResponse> listar() {
        return repo.findAll(Sort.by("id")).stream().map(Mapeador::usuario).toList();
    }

    public UsuarioResponse obtener(Long id) {
        return Mapeador.usuario(buscar(id));
    }

    @Transactional
    public UsuarioResponse crear(UsuarioRequest req) {
        validarUnicos(req, 0L);
        Usuario u = new Usuario();
        aplicar(u, req);
        return Mapeador.usuario(repo.saveAndFlush(u));
    }

    @Transactional
    public UsuarioResponse actualizar(Long id, UsuarioRequest req) {
        Usuario u = buscar(id);
        validarUnicos(req, id);
        aplicar(u, req);
        return Mapeador.usuario(repo.saveAndFlush(u));
    }

    @Transactional
    public void eliminar(Long id) {
        repo.delete(buscar(id));
        repo.flush();
    }

    private Usuario buscar(Long id) {
        return repo.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("Usuario", id));
    }

    /** idActual = 0 al crear (ningún registro tiene id 0), o el id propio al actualizar. */
    private void validarUnicos(UsuarioRequest req, Long idActual) {
        if (repo.existsByCorreoIgnoreCaseAndIdNot(req.correo().trim(), idActual)) {
            throw new ConflictoException("Ya existe un usuario con el correo " + req.correo());
        }
        if (repo.existsByTipoDocumentoIdAndNumeroDocumentoAndIdNot(req.tipoDocumentoId(), req.numeroDocumento().trim(), idActual)) {
            throw new ConflictoException("Ya existe un usuario con ese tipo y número de documento");
        }
    }

    private void aplicar(Usuario u, UsuarioRequest req) {
        TipoDocumento tipo = tipos.findById(req.tipoDocumentoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Tipo de documento", req.tipoDocumentoId()));
        u.setNombres(req.nombres().trim());
        u.setApellidos(req.apellidos().trim());
        u.setCorreo(req.correo().trim().toLowerCase());
        u.setTipoDocumento(tipo);
        u.setNumeroDocumento(req.numeroDocumento().trim());
        u.setTelefono(req.telefono() == null || req.telefono().isBlank() ? null : req.telefono().trim());
        u.setEstado(req.estado() == null ? "ACTIVO" : req.estado());
    }
}
