import CrudPage from "../components/CrudPage";

const TIPOS_DOC = { ruta: "/api/tipos-documento", texto: (t) => `${t.codigo} - ${t.nombre}` };

const campos = [
  { name: "nombres", label: "Nombres", requerido: true, maxLength: 80 },
  { name: "apellidos", label: "Apellidos", requerido: true, maxLength: 80 },
  { name: "correo", label: "Correo", type: "email", requerido: true, maxLength: 120, placeholder: "nombre@correo.com" },
  { name: "tipoDocumentoId", label: "Tipo de documento", requerido: true, numerico: true, opciones: TIPOS_DOC },
  { name: "numeroDocumento", label: "Número de documento", requerido: true, maxLength: 20 },
  { name: "telefono", label: "Teléfono", maxLength: 20 },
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
  { etiqueta: "Nombre", mostrar: (u) => `${u.nombres} ${u.apellidos}` },
  { etiqueta: "Correo", clave: "correo" },
  { etiqueta: "Documento", mostrar: (u) => `${u.tipoDocumentoSigla} ${u.numeroDocumento}` },
  { etiqueta: "Teléfono", clave: "telefono" },
  { etiqueta: "Estado", mostrar: (u) => <span className="chip">{u.estado}</span> },
];

function Usuarios() {
  return (
    <CrudPage
      titulo="Usuarios"
      intro="Administra la información básica de las personas registradas en el sistema."
      recurso="/api/usuarios"
      nombreSingular="Usuario"
      campos={campos}
      columnas={columnas}
      nombreItem={(u) => `${u.nombres} ${u.apellidos}`}
      valoresIniciales={{ estado: "ACTIVO" }}
    />
  );
}

export default Usuarios;
