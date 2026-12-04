package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.CatalogoResponse;
import com.sena.sistemaaprendices.repository.ProgramaFormacionRepository;
import com.sena.sistemaaprendices.repository.TipoDocumentoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CatalogoService {

    private final TipoDocumentoRepository tipos;
    private final ProgramaFormacionRepository programas;

    public CatalogoService(TipoDocumentoRepository tipos, ProgramaFormacionRepository programas) {
        this.tipos = tipos;
        this.programas = programas;
    }

    public List<CatalogoResponse> tiposDocumento() {
        return tipos.findAll(Sort.by("id")).stream()
                .map(t -> new CatalogoResponse(t.getId(), t.getSigla(), t.getNombre())).toList();
    }

    public List<CatalogoResponse> programas() {
        return programas.findAll(Sort.by("id")).stream()
                .map(p -> new CatalogoResponse(p.getId(), p.getCodigoPrograma(), p.getNombre())).toList();
    }
}
