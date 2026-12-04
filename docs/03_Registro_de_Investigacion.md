# 03. Registro de investigación

> **Importante:** la guía exige que **cada integrante explique con sus propias palabras** qué investigó y cómo lo aplicó. Por eso las columnas “¿Qué aprendimos?” están vacías: deben llenarlas ustedes. La columna “¿Dónde lo aplicamos?” trae el lugar real del proyecto como punto de partida.

| Tema investigado | Fuente consultada | ¿Qué aprendimos? (completar) | ¿Dónde lo aplicamos? |
|---|---|---|---|
| Spring Boot | https://spring.io/projects/spring-boot | | `SistemaAprendicesApplication.java`, `pom.xml` |
| API REST / HTTP (GET, POST, PUT, DELETE) | https://developer.mozilla.org/es/docs/Web/HTTP | | Paquete `controller` |
| JSON | https://developer.mozilla.org/es/docs/Learn/JavaScript/Objects/JSON | | Records de `dto`, `api.js` |
| Arquitectura por capas | https://spring.io/guides | | Paquetes `controller`, `service`, `repository`, `model` |
| Spring Data JPA | https://spring.io/projects/spring-data-jpa | | Paquete `repository` (métodos `existsBy…`, `findBy…`) |
| Hibernate / relaciones JPA | https://hibernate.org/orm/documentation | | `Ficha` (`@ManyToMany`), `Aprendiz` (`@ManyToOne`) |
| Relaciones en MySQL | https://dev.mysql.com/doc/ | | `database/bd_sistema_aprendices.sql` |
| Validaciones (Bean Validation) | https://spring.io/guides/gs/validating-form-input | | Anotaciones `@NotBlank`, `@DecimalMax`… en `dto` |
| Manejo de errores | https://spring.io/blog/2013/11/01/exception-handling-in-spring-mvc | | `ManejadorGlobalExcepciones.java` |
| React: formularios y tablas dinámicas | https://react.dev/ | | `components/CrudPage.jsx` |
| Fetch / consumo de API | https://developer.mozilla.org/es/docs/Web/API/Fetch_API | | `src/api/api.js` |
| CORS | https://developer.mozilla.org/es/docs/Web/HTTP/CORS | | `config/CorsConfig.java` |
| Postman | https://learning.postman.com/ | | `postman/*.json` |
| Swagger / OpenAPI | https://swagger.io/specification/ | | `/swagger-ui.html` (springdoc) |
| Git y GitHub | https://docs.github.com/ | | Repositorio |
| Variables de entorno / proteger credenciales | https://docs.spring.io/spring-boot/reference/features/external-config.html | | `application.properties`, `.env.example` |

*Verifiquen que cada enlace siga vigente antes de entregar y agreguen las fuentes adicionales que realmente usen.*

## Soluciones técnicas tomadas de fuentes externas (sección 17 de la guía)
Anoten aquí cualquier fragmento adaptado de una fuente externa o de una herramienta de IA, indicando la fuente. Este proyecto fue generado con apoyo de IA (Claude); la guía permite la IA como apoyo, pero **cada integrante debe comprender y poder explicar y modificar el código** durante la sustentación.
