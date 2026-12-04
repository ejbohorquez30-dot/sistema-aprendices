import CrudPage from "../components/CrudPage";

const campos = [
  { name: "codigo", label: "Código", requerido: true, maxLength: 20 },
  { name: "nombre", label: "Nombre", requerido: true, maxLength: 200 },
  { name: "descripcion", label: "Descripción", type: "textarea", maxLength: 2000 },
  { name: "duracionHoras", label: "Duración (horas)", type: "number", min: 1, numerico: true, requerido: true },
  {
    name: "tipo",
    label: "Tipo",
    opciones: [
      { valor: "TECNICA", texto: "Técnica" },
      { valor: "TRANSVERSAL", texto: "Transversal" },
    ],
  },
  {
    name: "estado",
    label: "Estado",
    opciones: [
      { valor: "ACTIVO", texto: "Activo" },
      { valor: "INACTIVO", texto: "Inactivo" },
    ],
  },
];

const columnas = [
  { etiqueta: "ID", clave: "id" },
  { etiqueta: "Código", clave: "codigo" },
  { etiqueta: "Nombre", clave: "nombre" },
  { etiqueta: "Horas", clave: "duracionHoras" },
  { etiqueta: "Tipo", clave: "tipo" },
  { etiqueta: "Estado", mostrar: (c) => <span className="chip">{c.estado}</span> },
];

const detalle = [
  {
    titulo: "Fichas relacionadas",
    ruta: (c) => `/api/competencias/${c.id}/fichas`,
    texto: (f) => `Ficha ${f.numeroFicha} - ${f.programaNombre}`,
  },
];

function Competencias() {
  return (
    <CrudPage
      titulo="Competencias"
      intro="Administra las competencias de los programas de formación y consulta en qué fichas se desarrollan."
      recurso="/api/competencias"
      nombreSingular="Competencia"
      campos={campos}
      columnas={columnas}
      nombreItem={(c) => `${c.codigo} - ${c.nombre}`}
      valoresIniciales={{ estado: "ACTIVO", tipo: "TECNICA" }}
      detalle={detalle}
    />
  );
}

export default Competencias;
