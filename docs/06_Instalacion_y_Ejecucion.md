# 06. Documento técnico de instalación y ejecución

## Requisitos
| Herramienta | Versión |
|---|---|
| JDK | 21 |
| Maven | 3.9+ (o usar el IDE: IntelliJ / VS Code / Eclipse) |
| MySQL | 8.4 LTS |
| Node.js | 20 o superior (con npm) |
| Postman | opcional (pruebas) |

## 1. Base de datos
```bash
mysql -u root -p < database/bd_sistema_aprendices.sql
```
(o abrir el script en MySQL Workbench y ejecutarlo completo). **Atención:** el script hace `DROP DATABASE IF EXISTS bd_sistema_aprendices`, es decir, reinicia la base. Verifiquen con:
```sql
USE bd_sistema_aprendices; SHOW TABLES; SELECT COUNT(*) FROM aprendices;
```

## 2. Backend
```bash
cd backend
cp .env.example .env        # Windows: copy .env.example .env
# edite .env y ponga su usuario/clave de MySQL
mvn spring-boot:run
```
- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

Las credenciales se leen de `.env` (o de variables de entorno `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`). El archivo `.env` está en `.gitignore`: **no lo suban a GitHub**.

## 3. Frontend
```bash
cd frontend
cp .env.example .env
npm install
npm run dev
```
Abrir http://localhost:5173 (si cambian el puerto del backend, ajusten `VITE_API_URL` y `CORS_ORIGINS`).

## 4. Pruebas
Importar `postman/Sistema_Aprendices.postman_collection.json` en Postman y ejecutar con *Collection Runner*.

## 5. Problemas frecuentes
| Síntoma | Causa probable | Solución |
|---|---|---|
| `Access denied for user` | Usuario/clave incorrectos | Revisar `backend/.env` |
| `Unknown database 'bd_sistema_aprendices'` | No se ejecutó el script SQL | Ejecutar el paso 1 |
| `Communications link failure` | MySQL apagado o puerto distinto | Iniciar MySQL / ajustar `DB_URL` |
| Frontend: “No se pudo conectar con el servidor” | Backend apagado o URL errónea | Iniciar backend; revisar `VITE_API_URL` |
| Error CORS en la consola del navegador | El frontend corre en un puerto distinto al permitido | Ajustar `CORS_ORIGINS` en `backend/.env` |
| `Port 8080 was already in use` | Otro programa usa el puerto | Cambiar `server.port` o cerrar el otro programa |
| `Table ... doesn't exist` / `Unknown column` | BD creada con un script antiguo | Volver a ejecutar el script SQL de esta carpeta |
