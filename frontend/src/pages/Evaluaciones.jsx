import CrudPage from "../components/CrudPage";

const APRENDICES = { ruta: "/api/aprendices", texto: (a) => `${a.nombres} ${a.apellidos} (${a.numeroDocumento})` };
const COMPETENCIAS = { ruta: "/api/competencias", texto: (c) => `${c.codigo} - ${c.nombre}` };
const INSTRUCTORES = { ruta: "/api/instructores", texto: (i) => `${i.nombres} ${i.apellidos}` };

const campos = [
  { name: "aprendizId", label: "Aprendiz", requerido: true, numerico: true, opciones: APRENDICES },
  { name: "competenciaId", label: "Competencia", requerido: true, numerico: true, opciones: COMPETENCIAS },
  { name: "instructorId", label: "Instructor evaluador", requerido: true, numerico: true, opciones: INSTRUCTORES },
  { name: "fechaEvaluacion", label: "Fecha", type: "date", requerido: true },
  { name: "calificacion", label: "Calificación (0.0 a 5.0)", type: "number", min: 0, max: 5, step: 0.1, numerico: true, requerido: true },
  { name: "observaciones", label: "Observaciones", type: "textarea", maxLength: 500 },
];

const columnas = [
  { etiqueta: "ID", clave: "id" },
  { etiqueta: "Aprendiz", clave: "aprendizNombre" },
  { etiqueta: "Competencia", clave: "competenciaNombre" },
  { etiqueta: "Evaluador", clave: "instructorNombre" },
  { etiqueta: "Fecha", clave: "fechaEvaluacion" },
  { etiqueta: "Nota", clave: "calificacion" },
  {
    etiqueta: "Resultado",
    mostrar: (e) => (
      <span className={`chip ${e.resultado === "APROBADO" ? "chip--ok" : "chip--mal"}`}>
        {e.resultado === "APROBADO" ? "Aprobado" : "No aprobado"}
      </span>
    ),
  },
];

const filtros = [
  { nombre: "aprendiz", etiqueta: "Filtrar por aprendiz", opciones: APRENDICES, ruta: (id) => `/api/evaluaciones/aprendiz/${id}` },
  { nombre: "competencia", etiqueta: "Filtrar por competencia", opciones: COMPETENCIAS, ruta: (id) => `/api/evaluaciones/competencia/${id}` },
];

function Evaluaciones() {
  return (
    <CrudPage
      titulo="Evaluaciones"
      intro="Escala de 0.0 a 5.0. El resultado (aprobado con 3.0 o más) lo calcula el servidor."
      recurso="/api/evaluaciones"
      nombreSingular="Evaluación"
      campos={campos}
      columnas={columnas}
      nombreItem={(e) => `${e.aprendizNombre} - ${e.competenciaNombre}`}
      filtros={filtros}
    />
  );
}

export default Evaluaciones;
