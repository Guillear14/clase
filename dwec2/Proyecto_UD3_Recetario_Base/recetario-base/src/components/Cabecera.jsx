// Importamos el icono de gorro de chef que se muestra en la cabecera.
import { ChefHat } from "lucide-react";

// Componente que representa la cabecera con el título y subtítulo del recetario.
export default function Cabecera() {
  return (
    // Etiqueta semántica para el encabezado de la página.
    <header className="flex items-center gap-3 mb-6">
      {/* Icono decorativo de la aplicación. */}
      <ChefHat className="size-10 text-orange-600" />
      <div>
        {/* Título principal del recetario. */}
        <h1 className="text-3xl font-bold text-slate-800">
          Recetario La Matisse
        </h1>
        {/* Descripción breve que identifica el contexto de las recetas. */}
        <p className="text-slate-500">Recetas valencianas para 2º DAM</p>
      </div>
    </header>
  );
}
