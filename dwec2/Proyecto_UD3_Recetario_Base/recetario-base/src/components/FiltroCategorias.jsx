// Componente que muestra los botones para filtrar las recetas por categoría.
export default function FiltroCategorias({ categorias, activa, onCambiar }) {
  return (
    // Navegación visual que contiene todos los botones de categorías.
    <nav className="flex flex-wrap gap-2 mb-6">
      {/* Recorremos el array de categorías y creamos un botón por cada una. */}
      {categorias.map((cat) => (
        <button
          key={cat}
          type="button"
          // Al pulsar, avisamos al componente padre para cambiar la categoría activa.
          onClick={() => onCambiar(cat)}
          // Aplicamos estilos diferentes si el botón corresponde a la categoría activa.
          className={
            cat === activa
              ? "px-4 py-1.5 rounded-full bg-orange-600 text-white font-semibold"
              : "px-4 py-1.5 rounded-full bg-white border border-slate-300 text-slate-700 hover:bg-orange-50"
          }
        >
          {cat}
        </button>
      ))}
    </nav>
  );
}
