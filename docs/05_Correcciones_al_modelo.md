# 05. Correcciones y cambios realizados sobre el material entregado

## A. Script SQL original (`bd_sistema_aprendices.sql`)

| # | Problema encontrado | Corrección |
|---|---|---|
| 1 | **Ninguna tabla tenía `PRIMARY KEY`**, pero las columnas eran `AUTO_INCREMENT`. En MySQL eso produce el error 1075 y el script no se ejecuta. | Se definió la clave primaria de cada tabla. |
| 2 | La base se llamaba `gestion_formacion`; la guía exige `bd_sistema_aprendices`. | Renombrada. |
| 3 | **Faltaban** las tablas `evaluaciones` y `ficha_competencia` que pide la guía (secciones 5 y 8). | Creadas con sus claves y restricciones. |
| 4 | `aprendices` no tenía la **ficha asociada** (dato mínimo exigido y relación “una ficha tiene muchos aprendices”). | Se agregó `id_ficha` (FK, opcional). |
| 5 | `usuarios` estaba pensada para autenticación (`clave_hash`, `id_rol`, `ultimo_acceso`) y la guía dice que **no** se implementa login ni roles en esta entrega; además no tenía nombres, documento ni teléfono, que sí exige el Módulo 1. | `usuarios` rediseñada con los datos mínimos del Módulo 1. |
| 6 | Tablas `roles`, `permisos`, `modulos`, `funcionalidades`, `bitacora` y `asignaciones` no son requeridas por la guía. | Se retiraron de esta entrega. Pueden reincorporarse cuando se implemente seguridad. El rol de “instructor evaluador” quedó en `evaluaciones.id_instructor` y el “instructor responsable” en `fichas.id_instructor_lider`. |
| 7 | No había restricciones contra duplicados. | `UNIQUE` en correos, (tipo+número de documento), número de ficha y código de competencia. |
| 8 | El valor `'MAÑANA'` (con ñ) en un `ENUM` es propenso a errores de codificación. | Se usa `MANANA`; el frontend lo muestra como “Mañana”. |
| 9 | Sin datos de prueba (Fase 3 de la guía). | Se agregaron datos ficticios coherentes. |
| 10 | Sin reglas de integridad de valores. | `CHECK` en calificación (0–5), fechas de ficha, cupo y horas. |

Se conservaron `tipos_documento` y `programas_formacion` (el aprendiz y el instructor requieren tipo de documento y la ficha requiere programa).

## B. Frontend (`mi-primer-react`)
- Todas las páginas consumían **JSONPlaceholder** (API externa de práctica). Ahora consumen el backend propio y muestran datos reales de MySQL.
- `Evaluaciones.jsx` usaba variables que no existían (`setEnviando`, `nombre`, `correo`, `setUsuarios`) y habría fallado al enviar; reescrito.
- La guía define PUT para actualizar; el frontend usaba PATCH en algunos módulos. Ahora usa POST/PUT/DELETE/GET.
- Se eliminó la lista de **cursos escrita a mano en `App.jsx`** y las páginas de práctica asociadas (Cursos, Registro, Administrar cursos): la guía no las pide y prohíbe tablas con datos escritos manualmente.
- Se agregaron: Dashboard, módulo Usuarios, `src/api/api.js` (cliente HTTP central) y `CrudPage` (componente reutilizable).
- El menú de navegación quedó con los módulos que exige la guía.

## C. Ajustes a la guía (propuestas del equipo de desarrollo)
- Se agregaron endpoints de relaciones y catálogos (ver `02_Diseno_Tecnico.md`).
- La guía dice “Spring Boot” sin versión: se usó **3.3.5** (compatible con Java 21 y springdoc 2.6).
- La guía pide “bibliotecas de componentes e iconos y justificar la elección”: la interfaz actual usa CSS propio. Si el equipo decide usar una biblioteca (p. ej. lucide-react o Material UI), debe justificarlo en el registro de investigación.
