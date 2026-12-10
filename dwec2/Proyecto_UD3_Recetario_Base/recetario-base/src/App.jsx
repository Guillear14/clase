// Proyecto UD3 · Recetario interactivo
// Nombre y apellidos: Guillermo Arambul

// Importamos useState para crear y actualizar el estado de la categoría seleccionada.
import { useState } from "react";
// Importamos los datos de categorías y recetas desde el archivo de datos.
import { categorias, recetas } from "./recetas.js";
// Importamos los componentes que forman la interfaz principal.
import Cabecera from "./components/Cabecera.jsx";
import FiltroCategorias from "./components/FiltroCategorias.jsx";
import Galeria from "./components/Galeria.jsx";

export default function App() {
  // Guarda la categoría activa; al iniciar, se muestran todas las recetas.
  const [categoria, setCategoria] = useState("Todas");

  // Calcula qué recetas deben mostrarse según la categoría seleccionada.
  const visibles =
    categoria === "Todas"
      ? recetas
      : recetas.filter((r) => r.categoria === categoria);

  // Actualiza el estado cuando el usuario pulsa una categoría del filtro.
  function handleCambiarCategoria(nueva) {
    setCategoria(nueva);
  }

  // Construye la estructura principal de la aplicación.
  return (
    <main className="min-h-screen bg-slate-50 px-4 py-8">
      <div className="max-w-5xl mx-auto">
        {/* Componente visual que muestra el título de la aplicación. */}
        <Cabecera />
        {/* Botones de filtro: recibe las categorías y el gestor de cambios. */}
        <FiltroCategorias
          categorias={categorias}
          activa={categoria}
          onCambiar={handleCambiarCategoria}
        />
        {/* Galería que muestra únicamente las recetas calculadas como visibles. */}
        <Galeria recetas={visibles} />
      </div>
    </main>
  );
}
