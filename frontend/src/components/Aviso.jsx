// Mensaje de éxito o error. Recibe { tipo: "ok" | "error", texto: "..." }
function Aviso({ mensaje }) {
  if (!mensaje) return null;
  return (
    <p className={`aviso aviso--${mensaje.tipo}`} role="status">
      {mensaje.texto}
    </p>
  );
}

export default Aviso;
