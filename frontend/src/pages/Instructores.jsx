import CrudPage from "../components/CrudPage";

const TIPOS_DOC = { ruta: "/api/tipos-documento", texto: (t) => `${t.codigo} - ${t.nombre}` };

const campos = [
  { name: "nombres", label: "Nombres", requerido: true, maxLength: 80 },
  { name: "apellidos", label: "Apellidos", requerido: true, maxLength: 80 },
  { name: "correo", label: "Correo", type: "email", requerido: true, maxLength: 120, placeholder: "nombre@correo.com" },
  { name: "tipoDocumentoId", label: "Tipo de documento", requerido: true, numerico: true, opciones: TIPOS_DOC },
  { name: "numeroDocumento", label: "Número de documento", requerido: true, maxLength: 20 },
  { name: "telefono", label: "Teléfono", maxLength: 20 },
  { name: "especialidad", label: "Especialidad", requerido: true, maxLength: 100 },
  {
    name: "tipoVinculacion",
    label: "Tipo de vinculación",
    opciones: [
      { valor: "PLANTA", texto: "Planta" },
      { valor: "CONTRATISTA", texto: "Contratista" },
    ],
  },
  {
    name: "estado",
    label: "Estado",
    opciones: [
      { valor: "ACTIVO", texto: "Activo" },
      { valor: "INACTIVO", texto: "Inactivo" },
      { valor: "SUSPENDIDO", texto: "Suspendido" },
    ],
  },
];

const columnas = [
  { etiqueta: "ID", clave: "id" },
  { etiqueta: "Nombre", mostrar: (i) => `${i.nombres} ${i.apellidos}` },
  { etiqueta: "Documento", mostrar: (i) => `${i.tipoDocumentoSigla} ${i.numeroDocumento}` },
  { etiqueta: "Correo", clave: "correo" },
  { etiqueta: "Especialidad", clave: "especialidad" },
  { etiqueta: "Estado", mostrar: (i) => <span className="chip">{i.estado}</span> },
];

const detalle = [
  {
    titulo: "Fichas asignadas",
    ruta: (i) => `/api/instructores/${i.id}/fichas`,
    texto: (f) => `Ficha ${f.numeroFicha} - ${f.programaNombre} (${f.estado})`,
  },
];

function Instructores() {
  return (
    <CrudPage
      titulo="Instructores"
      intro="Administra a los instructores responsables de la formación y consulta sus fichas asignadas."
      recurso="/api/instructores"
      nombreSingular="Instructor"
      campos={campos}
      columnas={columnas}
      nombreItem={(i) => `${i.nombres} ${i.apellidos}`}
      valoresIniciales={{ estado: "ACTIVO", tipoVinculacion: "CONTRATISTA" }}
      detalle={detalle}
    />
  );
}

export default Instructores;
