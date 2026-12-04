import { Link } from "react-router-dom";

function Inicio() {
  return (
    <section className="hero">
      <div className="hero__texto">
        <h2>Sistema Integral de Gestión de Aprendices</h2>
        <p>
          Administra aprendices, instructores, fichas, competencias y evaluaciones
          desde una sola plataforma, conectada a la base de datos.
        </p>
        <div className="acciones">
          <Link className="btn btn--oro" to="/dashboard">
            Ver dashboard
          </Link>
          <Link className="btn btn--fantasma" to="/aprendices">
            Gestionar aprendices
          </Link>
        </div>
      </div>
      <div className="hero__forma" aria-hidden="true">
        <span></span>
        <span></span>
        <span></span>
      </div>
    </section>
  );
}

export default Inicio;
