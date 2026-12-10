// Importamos el componente de tarjeta para representar cada receta.
import TarjetaReceta from "./TarjetaReceta.jsx";

// Componente que recibe un array de recetas y las muestra en forma de cuadrícula.
export default function Galeria({ recetas }) {
  // Si no existen recetas o el array está vacío, mostramos un mensaje informativo.
  if (!recetas || recetas.length === 0) {
    return (
      <p className="italic text-slate-500">No hay recetas en esta categoría.</p>
    );
  }

  return (
    // Contenedor adaptable: cambia de una a tres columnas según el tamaño de pantalla.
    <div className="grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
      {/* Creamos una TarjetaReceta por cada elemento recibido. */}
      {recetas.map((r) => (
        <TarjetaReceta key={r.id} receta={r} />
      ))}
    </div>
  );
}
