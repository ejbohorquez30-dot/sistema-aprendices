# 04. Plan de pruebas

Ejecuten la colección `postman/Sistema_Aprendices.postman_collection.json` (Collection Runner, carpeta **1** y luego **2**) y completen la columna **Resultado obtenido** con la evidencia (captura / respuesta real). Los tests automáticos de Postman verifican los códigos esperados.

## Pruebas obligatorias (sección 12 de la guía)

| # | Prueba | Solicitud | Resultado esperado | Resultado obtenido |
|---|---|---|---|---|
| 1 | Registrar aprendiz | `POST /api/aprendices` | 201; el registro aparece en la tabla `aprendices` de MySQL | |
| 2 | Consultar aprendices | `GET /api/aprendices` | 200; lista con los registros existentes | |
| 3 | Consultar por ID | `GET /api/aprendices/{id}` | 200; aprendiz solicitado | |
| 4 | Actualizar aprendiz | `PUT /api/aprendices/{id}` | 200; cambios guardados (verificar en MySQL) | |
| 5 | Eliminar aprendiz | `DELETE /api/aprendices/{id}` | 204; luego `GET` del mismo id → 404 | |
| 6 | Registrar ficha | `POST /api/fichas` | 201; ficha en tabla `fichas` | |
| 7 | Asociar aprendiz a ficha | `POST /api/aprendices` con `fichaId` y `GET /api/fichas/{id}/aprendices` | El aprendiz aparece en la ficha | |
| 8 | Registrar evaluación | `POST /api/evaluaciones` | 201; `resultado` calculado | |
| 9 | Consultar evaluaciones | `GET /api/evaluaciones` | 200; resultados registrados | |
| 10 | Consultar dashboard | `GET /api/dashboard/resumen` | 200; totales iguales a `SELECT COUNT(*)` en MySQL | |

## Pruebas adicionales (casos de error)

| # | Caso | Solicitud | Respuesta esperada |
|---|---|---|---|
| 11 | Identificador inexistente | `GET /api/aprendices/999999` | 404 · “Aprendiz con id 999999 no existe” |
| 12 | Campos obligatorios vacíos | `POST /api/aprendices` con textos vacíos | 400 · objeto `campos` con cada error |
| 13 | Documento duplicado | `POST /api/aprendices` con documento ya registrado | 409 · “Ya existe un aprendiz con ese tipo y número de documento” |
| 14 | Calificación fuera de rango | `POST /api/evaluaciones` con 5.5 (o -1) | 400 · `campos.calificacion` = “La calificación máxima es 5.0” |
| 15 | Evaluación con aprendiz inexistente | `POST /api/evaluaciones` con `aprendizId` 999999 | 404 · “Aprendiz con id 999999 no existe” |
| 16 | Nota límite | calificación 3.0 → APROBADO; 2.9 → NO_APROBADO | Resultado calculado por el servidor |
| 17 | Eliminar aprendiz con evaluaciones | `DELETE /api/aprendices/1` | 409 · violación de integridad |
| 18 | Ficha con fechas inválidas | `fechaFin` anterior a `fechaInicio` | 400 |
| 19 | Ficha con cupo lleno | asociar un aprendiz a ficha completa | 409 |
| 20 | Backend apagado | Abrir el frontend con el backend detenido | Mensaje “No se pudo conectar con el servidor…” |

## Evidencias de persistencia (sección 13)
1. Registrar un aprendiz desde la interfaz.
2. En MySQL: `SELECT * FROM aprendices ORDER BY id_aprendiz DESC LIMIT 1;`
3. Reiniciar el backend y confirmar que el registro sigue apareciendo (no está en memoria).

## Errores encontrados durante las pruebas (documentar)
| Error | Causa | Solución |
|---|---|---|
| | | |
