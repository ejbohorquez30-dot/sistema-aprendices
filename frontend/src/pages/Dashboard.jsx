import { useEffect, useState } from "react";
import { api } from "../api/api";

function Dashboard() {
  const [resumen, setResumen] = useState(null);
  const [evaluaciones, setEvaluaciones] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {
    const cargar = async () => {
      try {
        const [r, e] = await Promise.all([api("/api/dashboard/resumen"), api("/api/dashboard/evaluaciones")]);
        setResumen(r);
        setEvaluaciones(e);
      } catch (err) {
        setError(err.message);
      }
    };
    cargar();
  }, []);

  if (error) return <section className="pagina"><h2>Dashboard</h2><p className="aviso aviso--error">{error}</p></section>;
  if (!resumen || !evaluaciones) return <section className="pagina"><h2>Dashboard</h2><p className="vacio">Cargando indicadores...</p></section>;

  const totales = [
    ["Aprendices", resumen.totalAprendices],
    ["Aprendices activos", resumen.aprendicesActivos],
    ["Instructores", resumen.totalInstructores],
    ["Fichas", resumen.totalFichas],
    ["Fichas en ejecución", resumen.fichasEnEjecucion],
    ["Competencias", resumen.totalCompetencias],
    ["Evaluaciones", resumen.totalEvaluaciones],
    ["Usuarios", resumen.totalUsuarios],
  ];

  return (
    <section className="pagina">
      <h2>Dashboard</h2>
      <p className="pagina__intro">Indicadores calculados en tiempo real desde la base de datos.</p>

      <div className="rejilla">
        {totales.map(([etiqueta, valor]) => (
          <article className="tarjeta indicador" key={etiqueta}>
            <p className="indicador__valor">{valor}</p>
            <h3>{etiqueta}</h3>
          </article>
        ))}
      </div>

      <h3 className="subtitulo">Resumen de resultados de evaluación</h3>
      <div className="rejilla">
        <article className="tarjeta indicador">
          <p className="indicador__valor">{evaluaciones.aprobadas}</p>
          <h3>Aprobadas</h3>
        </article>
        <article className="tarjeta indicador">
          <p className="indicador__valor">{evaluaciones.noAprobadas}</p>
          <h3>No aprobadas</h3>
        </article>
        <article className="tarjeta indicador">
          <p className="indicador__valor">{evaluaciones.promedioCalificacion.toFixed(2)}</p>
          <h3>Promedio general</h3>
        </article>
        <article className="tarjeta indicador">
          <p className="indicador__valor">{evaluaciones.porcentajeAprobacion.toFixed(1)}%</p>
          <h3>Porcentaje de aprobación</h3>
        </article>
      </div>
      <p className="tarjeta__nota">Nota mínima aprobatoria: {evaluaciones.notaMinimaAprobatoria.toFixed(1)} (escala 0.0 a 5.0).</p>
    </section>
  );
}

export default Dashboard;
