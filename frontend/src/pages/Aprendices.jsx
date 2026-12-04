import CrudPage from "../components/CrudPage";

const TIPOS_DOC = { ruta: "/api/tipos-documento", texto: (t) => `${t.codigo} - ${t.nombre}` };
const FICHAS = { ruta: "/api/fichas", texto: (f) => `Ficha ${f.numeroFicha} - ${f.programaNombre}` };

const campos = [
  { name: "nombres", label: "Nombres", requerido: true, maxLength: 80 },
  { name: "apellidos", label: "Apellidos", requerido: true, maxLength: 80 },
  { name: "correo", label: "Correo", type: "email", requerido: true, maxLength: 120, placeholder: "nombre@correo.com" },
  { name: "tipoDocumentoId", label: "Tipo de documento", requerido: true, numerico: true, opciones: TIPOS_DOC },
  { name: "numeroDocumento", label: "Número de documento", requerido: true, maxLength: 20 },
  { name: "telefono", label: "Teléfono", maxLength: 20 },
  { name: "fechaNacimiento", label: "Fecha de nacimiento", type: "date" },
  { name: "direccion", label: "Dirección", maxLength: 150 },
  { name: "fichaId", label: "Ficha", numerico: true, opciones: FICHAS },
  {
    name: "estado",
    label: "Estado",
    opciones: [
      { valor: "ACTIVO", texto: "Activo" },
      { valor: "INACTIVO", texto: "Inactivo" },
      { valor: "RETIRADO", texto: "Retirado" },
      { valor: "EGRESADO", texto: "Egresado" },
    ],
  },
];

const columnas = [
  { etiqueta: "ID", clave: "id" },
  { etiqueta: "Nombre", mostrar: (a) => `${a.nombres} ${a.apellidos}` },
  { etiqueta: "Documento", mostrar: (a) => `${a.tipoDocumentoSigla} ${a.numeroDocumento}` },
  { etiqueta: "Correo", clave: "correo" },
  { etiqueta: "Ficha", mostrar: (a) => a.fichaNumero ?? "Sin ficha" },
  { etiqueta: "Estado", mostrar: (a) => <span className="chip">{a.estado}</span> },
];

const filtros = [
  { nombre: "ficha", etiqueta: "Filtrar por ficha", opciones: FICHAS, ruta: (id) => `/api/aprendices/ficha/${id}` },
];

const detalle = [
  {
    titulo: "Evaluaciones del aprendiz",
    ruta: (a) => `/api/evaluaciones/aprendiz/${a.id}`,
    texto: (e) => `${e.competenciaNombre}: ${e.calificacion} (${e.resultado === "APROBADO" ? "Aprobado" : "No aprobado"})`,
  },
];

function Aprendices() {
  return (
    <CrudPage
      titulo="Aprendices"
      intro="Registra, consulta, actualiza y elimina los aprendices. Los datos vienen directamente de MySQL."
      recurso="/api/aprendices"
      nombreSingular="Aprendiz"
      campos={campos}
      columnas={columnas}
      nombreItem={(a) => `${a.nombres} ${a.apellidos}`}
      valoresIniciales={{ estado: "ACTIVO" }}
      filtros={filtros}
      detalle={detalle}
    />
  );
}

export default Aprendices;
