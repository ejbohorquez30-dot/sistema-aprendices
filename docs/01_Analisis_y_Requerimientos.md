# 01. Análisis y requerimientos

**Proyecto:** Sistema Integral de Gestión de Aprendices (ADSO) · Guía de aprendizaje y desarrollo de proyecto

## 1. Problema
Un centro de formación maneja la información de aprendices, instructores, fichas, competencias y evaluaciones en documentos y hojas de cálculo independientes. Esto genera información duplicada o desactualizada, dificultad para consultar, errores al registrar evaluaciones y poca visibilidad del estado de los aprendices.

## 2. Solución propuesta
Aplicación web Full Stack con arquitectura cliente-servidor:

| Capa | Tecnología |
|---|---|
| Frontend | React 19 + Vite (SPA con react-router) |
| Backend | Java 21 + Spring Boot 3.3 (API REST, arquitectura por capas) |
| Persistencia | Spring Data JPA / Hibernate |
| Base de datos | MySQL 8.4 LTS (`bd_sistema_aprendices`) |
| Pruebas / docs | Postman, Swagger/OpenAPI (springdoc) |

**Alcance:** prototipo educativo **sin autenticación** (la guía lo indica). No debe exponerse públicamente ni usarse con datos personales reales.

## 3. Requerimientos funcionales

| Id | Requerimiento | Módulo |
|---|---|---|
| RF-01 | Registrar, listar, consultar, actualizar y eliminar usuarios | Usuarios |
| RF-02 | CRUD de aprendices; consultar por id y por ficha; ver su estado | Aprendices |
| RF-03 | CRUD de instructores; consultar las fichas asignadas | Instructores |
| RF-04 | CRUD de fichas; consultar aprendices e instructor responsable; asociar/quitar competencias | Fichas |
| RF-05 | CRUD de competencias; consultar fichas relacionadas | Competencias |
| RF-06 | CRUD de evaluaciones; consultar por aprendiz y por competencia; resultado calculado | Evaluaciones |
| RF-07 | Dashboard con totales, aprendices activos y resumen de resultados, calculados con datos reales | Dashboard |
| RF-08 | Interfaz web con tablas, formularios, detalle, edición, eliminación, mensajes y carga | Frontend |

## 4. Requerimientos no funcionales
- **RNF-01** Arquitectura por capas (controller / service / repository / model + dto).
- **RNF-02** Persistencia real en MySQL (nada de listas en memoria).
- **RNF-03** Respuestas de error coherentes en JSON (404, 400, 409, 500).
- **RNF-04** Credenciales fuera del repositorio (`.env` ignorado por Git).
- **RNF-05** API documentada con Swagger y probada con Postman.
- **RNF-06** Interfaz adaptable a distintos tamaños de pantalla.

## 5. Reglas de negocio
1. Calificación en escala **0.0 – 5.0**; aprueba con **3.0 o más**. El resultado lo calcula el servidor, no el cliente.
2. No se permiten documentos duplicados (tipo + número) ni correos duplicados por entidad.
3. La fecha de fin de una ficha debe ser posterior a su fecha de inicio.
4. Una ficha no admite más aprendices que su cupo máximo; tampoco se puede reducir el cupo por debajo de los aprendices ya asociados.
5. No se puede eliminar una ficha con aprendices, un instructor líder de fichas, una competencia asociada a fichas, ni un aprendiz/competencia con evaluaciones (respuesta 409).
6. No se evalúa a aprendices con estado RETIRADO o INACTIVO. *(Regla agregada por el equipo de desarrollo; puede ajustarse.)*

## 6. Relaciones (según la guía)
Ficha 1—N Aprendices · Instructor 1—N Fichas · Ficha N—M Competencias · Aprendiz 1—N Evaluaciones · Competencia 1—N Evaluaciones · cada Evaluación pertenece a un aprendiz, una competencia y un instructor evaluador.
