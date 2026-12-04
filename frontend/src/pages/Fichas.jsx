import { useEffect, useState } from "react";
import { api } from "../api/api";
import Aviso from "../components/Aviso";
import CrudPage from "../components/CrudPage";

const PROGRAMAS = { ruta: "/api/programas", texto: (p) => `${p.codigo} - ${p.nombre}` };
const INSTRUCTORES = { ruta: "/api/instructores", texto: (i) => `${i.nombres} ${i.apellidos}` };

const campos = [
  { name: "numeroFicha", label: "Número de ficha", requerido: true, maxLength: 15, placeholder: "Ej: 2900001" },
  { name: "programaId", label: "Programa", requerido: true, numerico: true, opciones: PROGRAMAS },
  { name: "instructorLiderId", label: "Instructor responsable", numerico: true, opciones: INSTRUCTORES },
  { name: "fechaInicio", label: "Fecha de inicio", type: "date", requerido: true },
  { name: "fechaFin", label: "Fecha de finalización", type: "date", requerido: true },
  {
    name: "jornada",
    label: "Jornada",
    requerido: true,
    opciones: [
      { valor: "MANANA", texto: "Mañana" },
      { valor: "TARDE", texto: "Tarde" },
      { valor: "NOCHE", texto: "Noche" },
      { valor: "MIXTA", texto: "Mixta" },
    ],
  },
  {
    name: "modalidad",
    label: "Modalidad",
    opciones: [
      { valor: "PRESENCIAL", texto: "Presencial" },
      { valor: "VIRTUAL", texto: "Virtual" },
      { valor: "A_DISTANCIA", texto: "A distancia" },
    ],
  },
  { name: "cupoMaximo", label: "Cupo máximo", type: "number", min: 1, max: 200, numerico: true },
  {
    name: "estado",
    label: "Estado",
    opciones: [
      { valor: "PLANEADA", texto: "Planeada" },
      { valor: "EN_EJECUCION", texto: "En ejecución" },
      { valor: "FINALIZADA", texto: "Finalizada" },
      { valor: "CANCELADA", texto: "Cancelada" },
    ],
  },
];

const columnas = [
  { etiqueta: "ID", clave: "id" },
  { etiqueta: "Ficha", clave: "numeroFicha" },
  { etiqueta: "Programa", clave: "programaNombre" },
  { etiqueta: "Instructor", mostrar: (f) => f.instructorLiderNombre ?? "Sin asignar" },
  { etiqueta: "Inicio", clave: "fechaInicio" },
  { etiqueta: "Fin", clave: "fechaFin" },
  { etiqueta: "Jornada", clave: "jornada" },
  { etiqueta: "Aprendices", mostrar: (f) => `${f.totalAprendices} / ${f.cupoMaximo}` },
  { etiqueta: "Estado", mostrar: (f) => <span className="chip">{f.estado}</span> },
];

// Aprendices asociados + gestión de las competencias de la ficha (relación N:M)
function FichaRelaciones({ ficha }) {
  const [aprendices, setAprendices] = useState([]);
  const [competencias, setCompetencias] = useState([]);
  const [todas, setTodas] = useState([]);
  const [elegida, setElegida] = useState("");
  const [mensaje, setMensaje] = useState(null);

  useEffect(() => {
    let vigente = true;
    (async () => {
      try {
        const [a, c, t] = await Promise.all([
          api(`/api/fichas/${ficha.id}/aprendices`),
          api(`/api/fichas/${ficha.id}/competencias`),
          api("/api/competencias"),
        ]);
        if (!vigente) return;
        setAprendices(a);
        setCompetencias(c);
        setTodas(t);
      } catch (e) {
        if (vigente) setMensaje({ tipo: "error", texto: e.message });
      }
    })();
    return () => {
      vigente = false;
    };
  }, [ficha.id]);

  const asociar = async () => {
    if (!elegida) return;
    try {
      setCompetencias(await api(`/api/fichas/${ficha.id}/competencias/${elegida}`, { method: "POST" }));
      setElegida("");
      setMensaje({ tipo: "ok", texto: "Competencia asociada a la ficha." });
    } catch (e) {
      setMensaje({ tipo: "error", texto: e.message });
    }
  };

  const quitar = async (competenciaId) => {
    try {
      setCompetencias(await api(`/api/fichas/${ficha.id}/competencias/${competenciaId}`, { method: "DELETE" }));
      setMensaje({ tipo: "ok", texto: "Competencia quitada de la ficha." });
    } catch (e) {
      setMensaje({ tipo: "error", texto: e.message });
    }
  };

  const disponibles = todas.filter((t) => !competencias.some((c) => c.id === t.id));

  return (
    <>
      <div className="detalle__lista">
        <h4>Aprendices de la ficha</h4>
        {aprendices.length === 0 ? (
          <p className="vacio">Esta ficha aún no tiene aprendices.</p>
        ) : (
          <ul>
            {aprendices.map((a) => (
              <li key={a.id}>
                {a.nombres} {a.apellidos} — {a.estado}
              </li>
            ))}
          </ul>
        )}
      </div>

      <div className="detalle__lista">
        <h4>Competencias de la ficha</h4>
        {competencias.length === 0 ? (
          <p className="vacio">Sin competencias asociadas.</p>
        ) : (
          <ul>
            {competencias.map((c) => (
              <li key={c.id}>
                {c.codigo} - {c.nombre}{" "}
                <button type="button" className="btn btn--peligro btn--mini" onClick={() => quitar(c.id)}>
                  Quitar
                </button>
              </li>
            ))}
          </ul>
        )}
        <div className="filtros">
          <div className="campo">
            <label htmlFor="asociar-comp">Asociar competencia</label>
            <select id="asociar-comp" value={elegida} onChange={(e) => setElegida(e.target.value)}>
              <option value="">Selecciona...</option>
              {disponibles.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.codigo} - {c.nombre}
                </option>
              ))}
            </select>
          </div>
          <button type="button" className="btn" onClick={asociar} disabled={!elegida}>
            Asociar
          </button>
        </div>
        <Aviso mensaje={mensaje} />
      </div>
    </>
  );
}

function Fichas() {
  return (
    <CrudPage
      titulo="Fichas"
      intro="Administra los grupos de formación, su instructor responsable, sus aprendices y sus competencias."
      recurso="/api/fichas"
      nombreSingular="Ficha"
      campos={campos}
      columnas={columnas}
      nombreItem={(f) => `Ficha ${f.numeroFicha}`}
      valoresIniciales={{ estado: "PLANEADA", modalidad: "PRESENCIAL", cupoMaximo: 30 }}
      renderDetalle={(ficha) => <FichaRelaciones key={ficha.id} ficha={ficha} />}
    />
  );
}

export default Fichas;
