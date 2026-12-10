// useState permite guardar y modificar estados dentro de este componente.
import { useState } from "react";
// Importamos los iconos utilizados en la tarjeta de receta.
import {
  Clock,
  Leaf,
  ShoppingCart,
  Heart,
  Minus,
  Plus,
  ChevronUp,
  ChevronDown,
} from "lucide-react";

// Convierte una cantidad numérica en texto y la redondea a una sola cifra decimal.
function formatear(n) {
  return String(Math.round(n * 10) / 10);
}

// Componente que representa una receta individual y sus controles interactivos.
export default function TarjetaReceta({ receta }) {
  // Extraemos los datos principales recibidos mediante props.
  const {
    nombre,
    emoji,
    minutos,
    vegetariana,
    ingredientes = [],
    estadoFavorito = false,
  } = receta;

  // Estados locales: favorito, número de raciones e ingredientes visibles.
  const [favorita, setFavorita] = useState(estadoFavorito);
  const [raciones, setRaciones] = useState(receta.raciones);
  const [verIngredientes, setVerIngredientes] = useState(true);
  // Factor usado para recalcular las cantidades según las raciones seleccionadas.
  const factor = raciones / receta.raciones;

  // Construye el mensaje de la lista de la compra y lo muestra con alert.
  function handleListaCompra() {
    const lineas = ingredientes
      .map(
        (ing) =>
          `- ${formatear(ing.cantidad * factor)} ${ing.unidad} de ${ing.nombre}`,
      )
      .join("\n");
    alert(`${nombre}\n\n${lineas}`);
  }

  // Cambia el estado del botón de favorito invirtiendo su valor actual.
  function handleToggleFavorita() {
    setFavorita((valorActual) => !valorActual);
  }

  return (
    // Contenedor principal de la tarjeta.
    <article className="bg-white rounded-2xl shadow-sm border border-slate-200 p-5 flex flex-col gap-3">
      {/* Cabecera de la tarjeta: nombre, emoji y botón favorito. */}
      <div className="flex items-start justify-between gap-3">
        <h2 className="text-xl font-bold text-slate-800">
          <span className="mr-2">{emoji}</span>
          {nombre}
        </h2>

        {/* Botón que alterna el estado de favorito. */}
        <button
          type="button"
          aria-label={favorita ? "Quitar de favoritos" : "Añadir a favoritos"}
          onClick={handleToggleFavorita}
          className="p-1 rounded-full hover:bg-red-50"
        >
          <Heart
            className={
              favorita
                ? "size-6 fill-red-500 text-red-500"
                : "size-6 text-slate-400"
            }
          />
        </button>
      </div>

      {/* Información adicional: tiempo de preparación y tipo vegetariano. */}
      <div className="flex flex-wrap gap-3 text-sm text-slate-600">
        <span className="flex items-center gap-1">
          <Clock className="size-4" /> {minutos} min
        </span>

        {vegetariana && (
          <span className="flex items-center gap-1 text-green-700">
            <Leaf className="size-4" />
            Vegetariana
          </span>
        )}
      </div>

      {/* Controles para mostrar ingredientes y cambiar las raciones. */}
      <div className="flex items-center justify-between gap-3">
        {/* Alterna entre mostrar y ocultar la lista de ingredientes. */}
        <button
          type="button"
          onClick={() => setVerIngredientes((valorActual) => !valorActual)}
          className="flex items-center gap-1 text-sm font-semibold text-orange-700 self-start"
        >
          {verIngredientes ? (
            <>
              <ChevronUp className="size-4" /> Ocultar ingredientes
            </>
          ) : (
            <>
              <ChevronDown className="size-4" /> Ver ingredientes
            </>
          )}
        </button>

        <div className="flex items-center gap-3">
          <span className="text-sm text-slate-600">Raciones:</span>
          {/* Disminuye las raciones sin permitir bajar de uno. */}
          <button
            type="button"
            onClick={() =>
              setRaciones((valorActual) => Math.max(1, valorActual - 1))
            }
            disabled={raciones === 1}
            className="p-1 rounded-full border border-slate-300 disabled:opacity-30"
          >
            <Minus className="size-4" />
          </button>
          {/* Cantidad de raciones seleccionada actualmente. */}
          <span className="w-6 text-center font-bold">{raciones}</span>
          {/* Aumenta las raciones sin permitir superar doce. */}
          <button
            type="button"
            onClick={() =>
              setRaciones((valorActual) => Math.min(12, valorActual + 1))
            }
            disabled={raciones === 12}
            className="p-1 rounded-full border border-slate-300 disabled:opacity-30"
          >
            <Plus className="size-4" />
          </button>
        </div>
      </div>

      {/* Lista visible únicamente cuando el estado verIngredientes es true. */}
      {verIngredientes && (
        <ul className="text-sm text-slate-700 list-disc pl-5">
          {ingredientes.map((ing) => (
            <li key={ing.nombre}>
              {formatear(ing.cantidad * factor)} {ing.unidad} de {ing.nombre}
            </li>
          ))}
        </ul>
      )}

      {/* Botón que genera la lista de la compra adaptada a las raciones. */}
      <button
        type="button"
        onClick={handleListaCompra}
        className="mt-auto flex items-center justify-center gap-2 rounded-lg bg-slate-800 text-white py-2 hover:bg-slate-700"
      >
        <ShoppingCart className="size-4" /> Lista de la compra
      </button>
    </article>
  );
}
