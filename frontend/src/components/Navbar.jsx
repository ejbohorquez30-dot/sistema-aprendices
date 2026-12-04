import { NavLink } from "react-router-dom";

const enlaces = [
  { to: "/", texto: "Inicio" },
  { to: "/dashboard", texto: "Dashboard" },
  { to: "/usuarios", texto: "Usuarios" },
  { to: "/aprendices", texto: "Aprendices" },
  { to: "/instructores", texto: "Instructores" },
  { to: "/fichas", texto: "Fichas" },
  { to: "/competencias", texto: "Competencias" },
  { to: "/evaluaciones", texto: "Evaluaciones" },
  { to: "/Acerca-de-nosotros", texto: "Acerca de nosotros" },
];

function Navbar() {
  return (
    <nav className="navbar" aria-label="Principal">
      <div className="navbar__inner">
        {enlaces.map((enlace) => (
          <NavLink key={enlace.to} to={enlace.to} end={enlace.to === "/"}>
            {enlace.texto}
          </NavLink>
        ))}
      </div>
    </nav>
  );
}

export default Navbar;
