import { useCallback, useEffect, useState } from "react";
import { api } from "../api/api";
import Aviso from "./Aviso";
import Metodo from "./Metodo";

// Página CRUD reutilizable: tabla + formulario + detalle, conectada a la API real.
// Cada módulo (aprendices, fichas, etc.) solo describe sus campos y columnas.

const SIN_FILTROS = []; // constante estable: evita recargas infinitas por un [] nuevo en cada render
const SIN_DETALLE = [];

function valoresVacios(campos, iniciales = {}) {
  const v = {};
  campos.forEach((c) => (v[c.name] = iniciales[c.name] ?? ""));
  return v;
}

function aSolicitud(campos, valores) {
  const cuerpo = {};
  campos.forEach((c) => {
    const bruto = valores[c.name];
    if (bruto === "" || bruto === null || bruto === undefined) {
      cuerpo[c.name] = null;
    } else if (c.numerico) {
      cuerpo[c.name] = Number(bruto);
    } else {
      cuerpo[c.name] = typeof bruto === "string" ? bruto.trim() : bruto;
    }
  });
  return cuerpo;
}

function CrudPage({
  titulo,
  intro,
  recurso,
  nombreSingular,
  campos,
  columnas,
  nombreItem,
  valoresIniciales,
  filtros = SIN_FILTROS,
  detalle = SIN_DETALLE,
  renderDetalle,
}) {
  const [items, setItems] = useState([]);
  const [cargando, setCargando] = useState(true);
  const [errorCarga, setErrorCarga] = useState("");
  const [opciones, setOpciones] = useState({});
  const [valores, setValores] = useState(() => valoresVacios(campos, valoresIniciales));
  const [errCampos, setErrCampos] = useState({});
  const [editandoId, setEditandoId] = useState(null);
  const [enviando, setEnviando] = useState(false);
  const [mensaje, setMensaje] = useState(null);
  const [filtroActivo, setFiltroActivo] = useState({ nombre: null, valor: "" });
  const [seleccionado, setSeleccionado] = useState(null);
  const [extras, setExtras] = useState({});

  // Rutas GET según el filtro activo
  const rutaLista = useCallback(() => {
    const f = filtros.find((x) => x.nombre === filtroActivo.nombre);
    return f && filtroActivo.valor ? f.ruta(filtroActivo.valor) : recurso;
  }, [filtros, filtroActivo, recurso]);

  // Cada vez que cambia el filtro o se incrementa "recarga", se vuelve a consultar la API (GET)
  const [recarga, setRecarga] = useState(0);
  const recargar = () => setRecarga((n) => n + 1);

  useEffect(() => {
    let vigente = true; // evita pintar respuestas viejas si el usuario cambió de filtro
    (async () => {
      try {
        const datos = await api(rutaLista());
        if (!vigente) return;
        setItems(datos);
        setErrorCarga("");
      } catch (e) {
        if (!vigente) return;
        setItems([]);
        setErrorCarga(e.message);
      } finally {
        if (vigente) setCargando(false);
      }
    })();
    return () => {
      vigente = false;
    };
  }, [rutaLista, recarga]);

  // Opciones de las listas desplegables (campos y filtros) vienen del backend
  useEffect(() => {
    const fuentes = [...campos, ...filtros].filter((x) => x.opciones && !Array.isArray(x.opciones));
    fuentes.forEach(async (x) => {
      try {
        const datos = await api(x.opciones.ruta);
        setOpciones((previas) => ({
          ...previas,
          [x.opciones.ruta]: datos.map((d) => ({ valor: d[x.opciones.valor ?? "id"], texto: x.opciones.texto(d) })),
        }));
      } catch {
        /* si falla, el select queda vacío; el error principal se ve en la tabla */
      }
    });
  }, [campos, filtros]);

  const listaOpciones = (x) =>
    Array.isArray(x.opciones) ? x.opciones : (opciones[x.opciones?.ruta] ?? []);

  const cambiar = (nombre, valor) => {
    setValores((v) => ({ ...v, [nombre]: valor }));
    setErrCampos((e) => ({ ...e, [nombre]: undefined }));
  };

  const limpiarFormulario = () => {
    setValores(valoresVacios(campos, valoresIniciales));
    setErrCampos({});
    setEditandoId(null);
  };

  const validarLocal = () => {
    const errores = {};
    campos.forEach((c) => {
      if (c.requerido && String(valores[c.name] ?? "").trim() === "") {
        errores[c.name] = "Este campo es obligatorio";
      }
    });
    setErrCampos(errores);
    return Object.keys(errores).length === 0;
  };

  const guardar = async (evento) => {
    evento.preventDefault();
    setMensaje(null);
    if (!validarLocal()) return;
    setEnviando(true);
    try {
      const cuerpo = aSolicitud(campos, valores);
      if (editandoId) {
        await api(`${recurso}/${editandoId}`, { method: "PUT", body: cuerpo });
        setMensaje({ tipo: "ok", texto: `${nombreSingular} actualizado correctamente.` });
      } else {
        await api(recurso, { method: "POST", body: cuerpo });
        setMensaje({ tipo: "ok", texto: `${nombreSingular} registrado correctamente.` });
      }
      limpiarFormulario();
      setSeleccionado(null);
      recargar();
    } catch (e) {
      setErrCampos(e.campos ?? {});
      setMensaje({ tipo: "error", texto: e.message });
    } finally {
      setEnviando(false);
    }
  };

  const editar = (item) => {
    const v = {};
    campos.forEach((c) => (v[c.name] = item[c.name] ?? ""));
    setValores(v);
    setErrCampos({});
    setEditandoId(item.id);
    setMensaje(null);
    window.scrollTo({ top: 0, behavior: "smooth" });
  };

  const eliminar = async (item) => {
    if (!window.confirm(`¿Seguro que quieres eliminar: ${nombreItem(item)}?`)) return;
    setMensaje(null);
    try {
      await api(`${recurso}/${item.id}`, { method: "DELETE" });
      setMensaje({ tipo: "ok", texto: `${nombreSingular} eliminado.` });
      if (seleccionado?.id === item.id) setSeleccionado(null);
      if (editandoId === item.id) limpiarFormulario();
      recargar();
    } catch (e) {
      setMensaje({ tipo: "error", texto: e.message });
    }
  };

  // GET por id + datos relacionados del detalle
  const verDetalle = async (item) => {
    setMensaje(null);
    try {
      const completo = await api(`${recurso}/${item.id}`);
      setSeleccionado(completo);
      const resultado = {};
      for (const d of detalle) {
        try {
          resultado[d.titulo] = await api(d.ruta(completo));
        } catch {
          resultado[d.titulo] = [];
        }
      }
      setExtras(resultado);
    } catch (e) {
      setMensaje({ tipo: "error", texto: e.message });
    }
  };

  const cambiarFiltro = (nombre, valor) => {
    setCargando(true);
    setFiltroActivo({ nombre: valor ? nombre : null, valor });
  };

  return (
    <section className="pagina">
      <h2>{titulo}</h2>
      <p className="pagina__intro">{intro}</p>

      <form className={`panel ${editandoId ? "panel--put" : "panel--post"}`} onSubmit={guardar} noValidate>
        <div className="panel__cabecera">
          <Metodo tipo={editandoId ? "PUT" : "POST"} />
          <h3>{editandoId ? `Editar ${nombreSingular.toLowerCase()} #${editandoId}` : `Registrar ${nombreSingular.toLowerCase()}`}</h3>
        </div>
        <div className="panel__campos">
          {campos.map((c) => (
            <div className="campo" key={c.name}>
              <label htmlFor={`f-${c.name}`}>
                {c.label}
                {c.requerido && " *"}
              </label>
              {c.opciones ? (
                <select id={`f-${c.name}`} value={valores[c.name]} onChange={(e) => cambiar(c.name, e.target.value)}>
                  <option value="">{c.requerido ? "Selecciona..." : "— Ninguno —"}</option>
                  {listaOpciones(c).map((o) => (
                    <option key={o.valor} value={o.valor}>
                      {o.texto}
                    </option>
                  ))}
                </select>
              ) : c.type === "textarea" ? (
                <textarea
                  id={`f-${c.name}`}
                  rows={3}
                  maxLength={c.maxLength}
                  value={valores[c.name]}
                  onChange={(e) => cambiar(c.name, e.target.value)}
                />
              ) : (
                <input
                  id={`f-${c.name}`}
                  type={c.type ?? "text"}
                  placeholder={c.placeholder}
                  maxLength={c.maxLength}
                  min={c.min}
                  max={c.max}
                  step={c.step}
                  value={valores[c.name]}
                  onChange={(e) => cambiar(c.name, e.target.value)}
                />
              )}
              {errCampos[c.name] && <small className="campo__error">{errCampos[c.name]}</small>}
            </div>
          ))}
          <div className="acciones">
            <button className="btn" type="submit" disabled={enviando}>
              {enviando ? "Guardando..." : editandoId ? "Guardar cambios" : "Registrar"}
            </button>
            {editandoId && (
              <button className="btn btn--suave" type="button" onClick={limpiarFormulario}>
                Cancelar edición
              </button>
            )}
          </div>
        </div>
        <p className="panel__nota">Los campos marcados con * son obligatorios.</p>
      </form>

      <Aviso mensaje={mensaje} />

      {filtros.length > 0 && (
        <div className="filtros">
          {filtros.map((f) => (
            <div className="campo" key={f.nombre}>
              <label htmlFor={`filtro-${f.nombre}`}>{f.etiqueta}</label>
              <select
                id={`filtro-${f.nombre}`}
                value={filtroActivo.nombre === f.nombre ? filtroActivo.valor : ""}
                onChange={(e) => cambiarFiltro(f.nombre, e.target.value)}
              >
                <option value="">Todos</option>
                {listaOpciones(f).map((o) => (
                  <option key={o.valor} value={o.valor}>
                    {o.texto}
                  </option>
                ))}
              </select>
            </div>
          ))}
        </div>
      )}

      {cargando && <p className="vacio">Cargando...</p>}
      {errorCarga && <p className="aviso aviso--error">{errorCarga}</p>}
      {!cargando && !errorCarga && items.length === 0 && <p className="vacio">No hay registros para mostrar.</p>}

      {items.length > 0 && (
        <div className="tabla-contenedor">
          <table className="tabla">
            <thead>
              <tr>
                {columnas.map((c) => (
                  <th key={c.etiqueta}>{c.etiqueta}</th>
                ))}
                <th>Acciones</th>
              </tr>
            </thead>
            <tbody>
              {items.map((item) => (
                <tr key={item.id}>
                  {columnas.map((c) => (
                    <td key={c.etiqueta}>{c.mostrar ? c.mostrar(item) : (item[c.clave] ?? "—")}</td>
                  ))}
                  <td className="tabla__acciones">
                    <button type="button" className="btn btn--suave" onClick={() => verDetalle(item)}>
                      Ver
                    </button>
                    <button type="button" className="btn btn--suave" onClick={() => editar(item)}>
                      Editar
                    </button>
                    <button type="button" className="btn btn--peligro" onClick={() => eliminar(item)}>
                      Eliminar
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}

      {seleccionado && (
        <div className="panel detalle">
          <div className="panel__cabecera">
            <h3>Detalle: {nombreItem(seleccionado)}</h3>
            <button type="button" className="btn btn--suave" onClick={() => setSeleccionado(null)}>
              Cerrar
            </button>
          </div>
          <dl className="detalle__datos">
            {campos.map((c) => {
              const op = c.opciones ? listaOpciones(c).find((o) => String(o.valor) === String(seleccionado[c.name])) : null;
              return (
                <div key={c.name}>
                  <dt>{c.label}</dt>
                  <dd>{op ? op.texto : (seleccionado[c.name] ?? "—")}</dd>
                </div>
              );
            })}
          </dl>
          {detalle.map((d) => (
            <div key={d.titulo} className="detalle__lista">
              <h4>{d.titulo}</h4>
              {(extras[d.titulo] ?? []).length === 0 ? (
                <p className="vacio">Sin registros.</p>
              ) : (
                <ul>
                  {extras[d.titulo].map((x, i) => (
                    <li key={x.id ?? i}>{d.texto(x)}</li>
                  ))}
                </ul>
              )}
            </div>
          ))}
          {renderDetalle && renderDetalle(seleccionado)}
        </div>
      )}
    </section>
  );
}

export default CrudPage;
