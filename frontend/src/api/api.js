// Cliente HTTP central: todas las páginas llaman al backend a través de esta función.
// La URL del backend se configura en el archivo .env (variable VITE_API_URL).
export const API_URL = import.meta.env.VITE_API_URL ?? "http://localhost:8080";

export class ApiError extends Error {
  constructor(mensaje, estado, campos) {
    super(mensaje);
    this.estado = estado; // código HTTP (0 = no hubo conexión)
    this.campos = campos; // errores por campo cuando la validación falla (400)
  }
}

export async function api(ruta, { method = "GET", body } = {}) {
  let respuesta;
  try {
    respuesta = await fetch(`${API_URL}${ruta}`, {
      method,
      headers: body ? { "Content-Type": "application/json" } : undefined,
      body: body ? JSON.stringify(body) : undefined,
    });
  } catch {
    throw new ApiError("No se pudo conectar con el servidor. Verifica que el backend esté encendido.", 0, null);
  }

  if (respuesta.status === 204) return null; // DELETE exitoso: no hay cuerpo

  const datos = await respuesta.json().catch(() => null);
  if (!respuesta.ok) {
    throw new ApiError(datos?.mensaje ?? `Error ${respuesta.status}`, respuesta.status, datos?.campos ?? null);
  }
  return datos;
}
