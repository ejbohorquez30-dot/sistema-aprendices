# 02. Diseño técnico

## 1. Arquitectura general

```mermaid
flowchart LR
  U[Navegador] --> R[React + Vite<br/>localhost:5173]
  R -- "HTTP / JSON (fetch)" --> C[Controller]
  subgraph Spring Boot - localhost:8080
    C --> S[Service<br/>reglas de negocio]
    S --> P[Repository<br/>Spring Data JPA]
    P --> M[Model / Entity]
  end
  P -- "JDBC (Hibernate)" --> DB[(MySQL 8.4<br/>bd_sistema_aprendices)]
```

**Flujo de una consulta:** React hace `GET /api/aprendices` → el *Controller* recibe la solicitud → el *Service* aplica reglas → el *Repository* consulta MySQL → el Service convierte las entidades a DTO → el Controller responde JSON → React lo pinta en la tabla.

## 2. Estructura del backend

```
backend/src/main/java/com/sena/sistemaaprendices
├── controller   (recibe HTTP y coordina la respuesta)
├── service      (reglas del sistema; Mapeador entidad → DTO)
├── repository   (acceso a datos con Spring Data JPA)
├── model        (entidades JPA = tablas)
├── dto          (Request con validaciones / Response sin exponer entidades)
├── exception    (excepciones propias + manejador global → JSON uniforme)
├── config       (CORS y OpenAPI)
└── SistemaAprendicesApplication.java
```
Justificación de `dto`, `exception` y `config`: la guía permite proponer una organización mejor justificada mientras se mantengan separadas las responsabilidades. Los DTO evitan exponer entidades JPA (y problemas de carga perezosa/recursión); el manejador global centraliza los errores.

## 3. Modelo entidad-relación

```mermaid
erDiagram
  TIPOS_DOCUMENTO ||--o{ USUARIOS : "tipo de doc"
  TIPOS_DOCUMENTO ||--o{ APRENDICES : "tipo de doc"
  TIPOS_DOCUMENTO ||--o{ INSTRUCTORES : "tipo de doc"
  PROGRAMAS_FORMACION ||--o{ FICHAS : "se dicta en"
  INSTRUCTORES ||--o{ FICHAS : "es líder de"
  FICHAS ||--o{ APRENDICES : "agrupa"
  FICHAS ||--o{ FICHA_COMPETENCIA : ""
  COMPETENCIAS ||--o{ FICHA_COMPETENCIA : ""
  APRENDICES ||--o{ EVALUACIONES : "recibe"
  COMPETENCIAS ||--o{ EVALUACIONES : "se evalúa en"
  INSTRUCTORES ||--o{ EVALUACIONES : "evalúa"

  APRENDICES { bigint id_aprendiz PK
    varchar correo UK
    bigint id_tipo_documento FK
    varchar numero_documento "UK con tipo"
    bigint id_ficha FK
    enum estado }
  FICHAS { bigint id_ficha PK
    varchar numero_ficha UK
    bigint id_programa FK
    bigint id_instructor_lider FK
    date fecha_inicio
    date fecha_fin
    enum jornada }
  COMPETENCIAS { bigint id_competencia PK
    varchar codigo UK
    smallint duracion_horas }
  EVALUACIONES { bigint id_evaluacion PK
    bigint id_aprendiz FK
    bigint id_competencia FK
    bigint id_instructor FK
    decimal calificacion "0.0 a 5.0"
    enum resultado }
  FICHA_COMPETENCIA { bigint id_ficha PK_FK
    bigint id_competencia PK_FK }
```

Integridad: claves primarias y foráneas en todas las tablas; `UNIQUE` en correos, documentos (tipo+número), número de ficha y código de competencia; `CHECK` para calificación (0–5), fechas de ficha, cupo y horas.

## 4. Endpoints definitivos
Convención: GET consulta · POST registra · PUT actualiza · DELETE elimina.

| Módulo | Método | Endpoint | Respuesta OK |
|---|---|---|---|
| Usuarios | GET | `/api/usuarios` · `/api/usuarios/{id}` | 200 |
| | POST / PUT / DELETE | `/api/usuarios` · `/api/usuarios/{id}` | 201 / 200 / 204 |
| Aprendices | GET | `/api/aprendices` · `/{id}` · `/ficha/{fichaId}` | 200 |
| | POST / PUT / DELETE | `/api/aprendices` · `/{id}` | 201 / 200 / 204 |
| Instructores | GET | `/api/instructores` · `/{id}` · `/{id}/fichas` | 200 |
| | POST / PUT / DELETE | `/api/instructores` · `/{id}` | 201 / 200 / 204 |
| Fichas | GET | `/api/fichas` · `/{id}` · `/{id}/aprendices` · `/{id}/competencias` | 200 |
| | POST / PUT / DELETE | `/api/fichas` · `/{id}` | 201 / 200 / 204 |
| | POST / DELETE | `/api/fichas/{id}/competencias/{competenciaId}` (asociar / quitar) | 201 / 200 |
| Competencias | GET | `/api/competencias` · `/{id}` · `/{id}/fichas` | 200 |
| | POST / PUT / DELETE | `/api/competencias` · `/{id}` | 201 / 200 / 204 |
| Evaluaciones | GET | `/api/evaluaciones` · `/{id}` · `/aprendiz/{id}` · `/competencia/{id}` | 200 |
| | POST / PUT / DELETE | `/api/evaluaciones` · `/{id}` | 201 / 200 / 204 |
| Dashboard | GET | `/api/dashboard/resumen` · `/api/dashboard/evaluaciones` | 200 |
| Catálogos | GET | `/api/tipos-documento` · `/api/programas` | 200 |

**Agregados respecto a la propuesta de la guía:** `/api/instructores/{id}/fichas`, `/api/competencias/{id}/fichas` y `/api/fichas/{id}/competencias` (la guía pide consultar esas relaciones en los módulos), y los catálogos para llenar las listas desplegables.

## 5. Formato de errores
```json
{
  "estado": 400,
  "error": "Bad Request",
  "mensaje": "Hay datos inválidos en la solicitud",
  "campos": { "calificacion": "La calificación máxima es 5.0" },
  "ruta": "/api/evaluaciones",
  "fecha": "2026-11-30T20:15:00"
}
```
| Código | Cuándo |
|---|---|
| 400 | Datos inválidos, JSON mal formado, regla de negocio incumplida |
| 404 | El registro (o un registro referenciado) no existe |
| 409 | Duplicado, cupo lleno o registros relacionados que impiden eliminar |
| 500 | Error inesperado (el detalle solo queda en el log del servidor) |

## 6. Vistas del frontend
Inicio · Dashboard · Usuarios · Aprendices · Instructores · Fichas · Competencias · Evaluaciones · Acerca de nosotros. Los módulos usan un componente reutilizable (`CrudPage`) con tabla, formulario (POST/PUT), detalle (GET por id), eliminar con confirmación, mensajes de éxito/error, indicador de carga, mensaje de “sin registros” y validación de campos obligatorios. La URL del backend se configura en `frontend/.env` (`VITE_API_URL`).
