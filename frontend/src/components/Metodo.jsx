// Etiqueta de color para el método HTTP (POST, PUT, PATCH, DELETE)
function Metodo({ tipo }) {
  return <span className={`metodo metodo--${tipo.toLowerCase()}`}>{tipo}</span>;
}

export default Metodo;
