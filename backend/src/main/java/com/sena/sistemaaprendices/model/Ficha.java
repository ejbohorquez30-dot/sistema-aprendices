package com.sena.sistemaaprendices.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "fichas")
public class Ficha {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ficha")
    private Long id;

    @Column(name = "numero_ficha")
    private String numeroFicha;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "id_programa")
    private ProgramaFormacion programa;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "id_instructor_lider")
    private Instructor instructorLider;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @Column(name = "jornada")
    private String jornada;

    @Column(name = "modalidad")
    private String modalidad;

    @Column(name = "cupo_maximo")
    private Integer cupoMaximo;

    @Column(name = "estado")
    private String estado;

    @ManyToMany @JoinTable(name = "ficha_competencia", joinColumns = @JoinColumn(name = "id_ficha"), inverseJoinColumns = @JoinColumn(name = "id_competencia"))
    private Set<Competencia> competencias = new HashSet<>();

    @Column(name = "creado_en", insertable = false, updatable = false)
    private LocalDateTime creadoEn;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumeroFicha() { return numeroFicha; }
    public void setNumeroFicha(String numeroFicha) { this.numeroFicha = numeroFicha; }
    public ProgramaFormacion getPrograma() { return programa; }
    public void setPrograma(ProgramaFormacion programa) { this.programa = programa; }
    public Instructor getInstructorLider() { return instructorLider; }
    public void setInstructorLider(Instructor instructorLider) { this.instructorLider = instructorLider; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }
    public String getJornada() { return jornada; }
    public void setJornada(String jornada) { this.jornada = jornada; }
    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }
    public Integer getCupoMaximo() { return cupoMaximo; }
    public void setCupoMaximo(Integer cupoMaximo) { this.cupoMaximo = cupoMaximo; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Set<Competencia> getCompetencias() { return competencias; }
    public void setCompetencias(Set<Competencia> competencias) { this.competencias = competencias; }
    public LocalDateTime getCreadoEn() { return creadoEn; }
    public void setCreadoEn(LocalDateTime creadoEn) { this.creadoEn = creadoEn; }
}
