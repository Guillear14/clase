import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";
// TODO Hito 0: importa el plugin de Tailwind
import tailwindcss from "@tailwindcss/vite";

export default defineConfig({
  // TODO Hito 0: añade el plugin de Tailwind a la lista
  plugins: [react(), tailwindcss()],
});
