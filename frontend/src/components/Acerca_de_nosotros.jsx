import { useState } from "react";

function Acerca_de_nosotros() {
  const [informacion] = useState({
    titulo: "Acerca de nosotros",
    descripcion: "Somos una empresa dedicada a la formación en tecnologia.",
    mision: "Nuestra misión es formar profesionales altamente calificados en el área de la tecnología.",
    vision: "Nuestra visión es ser líderes en la formación tecnológica a nivel nacional e internacional."
  });

  const [mostrarMision, setMostrarMision] = useState(false);
  const [mostrarVision, setMostrarVision] = useState(false);

  return (
    <div className="acerca-de-nosotros">
      <h1>{informacion.titulo}</h1>
      <p>{informacion.descripcion}</p>

      <button className="botones" onClick={() => setMostrarMision(!mostrarMision)}>
        {mostrarMision ? "Ocultar misión" : "Ver misión"}
      </button>
      {mostrarMision && <p>{informacion.mision}</p>}

      <button className="botones" onClick={() => setMostrarVision(!mostrarVision)}>
        {mostrarVision ? "Ocultar visión" : "Ver visión"}
      </button>
      {mostrarVision && <p>{informacion.vision}</p>}
    </div>
  );
}

export default Acerca_de_nosotros;