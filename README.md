# Sistema Integral de Gestión de Aprendices

Aplicación web Full Stack (prototipo educativo, **sin autenticación**): React + Vite · Spring Boot 3 (Java 21) · Spring Data JPA · MySQL 8.4.

```
sistema-aprendices/
├── backend/    API REST Spring Boot (arquitectura por capas)
├── frontend/   React + Vite
├── database/   Script SQL (esquema + datos de prueba)
├── postman/    Colección de pruebas
└── docs/       Análisis, diseño, investigación, pruebas, instalación y manual
```

## Inicio rápido
1. `mysql -u root -p < database/bd_sistema_aprendices.sql`
2. `cd backend && cp .env.example .env` (poner su clave de MySQL) `&& mvn spring-boot:run`
3. `cd frontend && cp .env.example .env && npm install && npm run dev`
4. Abrir http://localhost:5173 · Swagger: http://localhost:8080/swagger-ui.html

Detalles y solución de problemas: [docs/06_Instalacion_y_Ejecucion.md](docs/06_Instalacion_y_Ejecucion.md).

> Prototipo académico: no exponerlo públicamente ni usarlo con datos personales reales sin añadir seguridad y privacidad.
