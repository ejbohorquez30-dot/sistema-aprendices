package com.sena.sistemaaprendices.service;

import com.sena.sistemaaprendices.dto.*;
import com.sena.sistemaaprendices.model.*;

/** Convierte entidades en DTOs de respuesta (así nunca se exponen las entidades JPA directamente). */
final class Mapeador {

    private Mapeador() {
    }

    static String nombreCompleto(String nombres, String apellidos) {
        return nombres + " " + apellidos;
    }

    static UsuarioResponse usuario(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombres(), u.getApellidos(), u.getCorreo(),
                u.getTipoDocumento().getId(), u.getTipoDocumento().getSigla(), u.getNumeroDocumento(),
                u.getTelefono(), u.getEstado());
    }

    static InstructorResponse instructor(Instructor i) {
        return new InstructorResponse(i.getId(), i.getNombres(), i.getApellidos(), i.getCorreo(),
                i.getTipoDocumento().getId(), i.getTipoDocumento().getSigla(), i.getNumeroDocumento(),
                i.getTelefono(), i.getEspecialidad(), i.getTipoVinculacion(), i.getEstado());
    }

    static AprendizResponse aprendiz(Aprendiz a) {
        Ficha f = a.getFicha();
        return new AprendizResponse(a.getId(), a.getNombres(), a.getApellidos(), a.getCorreo(),
                a.getTipoDocumento().getId(), a.getTipoDocumento().getSigla(), a.getNumeroDocumento(),
                a.getTelefono(), a.getFechaNacimiento(), a.getDireccion(),
                f == null ? null : f.getId(), f == null ? null : f.getNumeroFicha(), a.getEstado());
    }

    static CompetenciaResponse competencia(Competencia c) {
        return new CompetenciaResponse(c.getId(), c.getCodigo(), c.getNombre(), c.getDescripcion(),
                c.getDuracionHoras(), c.getTipo(), c.getEstado());
    }

    static FichaResponse ficha(Ficha f, long totalAprendices) {
        Instructor lider = f.getInstructorLider();
        return new FichaResponse(f.getId(), f.getNumeroFicha(), f.getPrograma().getId(), f.getPrograma().getNombre(),
                lider == null ? null : lider.getId(),
                lider == null ? null : nombreCompleto(lider.getNombres(), lider.getApellidos()),
                f.getFechaInicio(), f.getFechaFin(), f.getJornada(), f.getModalidad(), f.getCupoMaximo(),
                totalAprendices, f.getEstado());
    }

    static EvaluacionResponse evaluacion(Evaluacion e) {
        return new EvaluacionResponse(e.getId(), e.getAprendiz().getId(),
                nombreCompleto(e.getAprendiz().getNombres(), e.getAprendiz().getApellidos()),
                e.getCompetencia().getId(), e.getCompetencia().getNombre(),
                e.getInstructor().getId(), nombreCompleto(e.getInstructor().getNombres(), e.getInstructor().getApellidos()),
                e.getFechaEvaluacion(), e.getCalificacion(), e.getObservaciones(), e.getResultado());
    }
}
