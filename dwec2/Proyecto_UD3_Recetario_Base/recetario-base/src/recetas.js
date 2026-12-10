// Datos del recetario (ya hechos: no hace falta tocarlos)
export const categorias = ["Todas", "Arroces", "Entrantes", "Postres"];

export const recetas = [
  {
    id: 1, nombre: "Arroz al horno", emoji: "🍲", categoria: "Arroces",
    minutos: 90, raciones: 4, vegetariana: false,
    ingredientes: [
      { nombre: "arroz", cantidad: 400, unidad: "g" },
      { nombre: "garbanzos cocidos", cantidad: 200, unidad: "g" },
      { nombre: "morcillas", cantidad: 2, unidad: "ud." },
      { nombre: "patata", cantidad: 1, unidad: "ud." },
      { nombre: "tomates", cantidad: 2, unidad: "ud." },
    ],
  },
  {
    id: 2, nombre: "Paella de verduras", emoji: "🥘", categoria: "Arroces",
    minutos: 60, raciones: 4, vegetariana: true,
    ingredientes: [
      { nombre: "arroz", cantidad: 400, unidad: "g" },
      { nombre: "judía verde", cantidad: 200, unidad: "g" },
      { nombre: "garrofó", cantidad: 150, unidad: "g" },
      { nombre: "alcachofas", cantidad: 4, unidad: "ud." },
    ],
  },
  {
    id: 3, nombre: "Ensalada valenciana", emoji: "🥬", categoria: "Entrantes",
    minutos: 15, raciones: 2, vegetariana: true,
    ingredientes: [
      { nombre: "lechuga", cantidad: 1, unidad: "ud." },
      { nombre: "tomates", cantidad: 2, unidad: "ud." },
      { nombre: "cebolla", cantidad: 0.5, unidad: "ud." },
      { nombre: "aceitunas", cantidad: 50, unidad: "g" },
    ],
  },
  {
    id: 4, nombre: "Esgarraet", emoji: "🌶️", categoria: "Entrantes",
    minutos: 30, raciones: 4, vegetariana: false,
    ingredientes: [
      { nombre: "pimientos rojos", cantidad: 2, unidad: "ud." },
      { nombre: "bacalao desalado", cantidad: 200, unidad: "g" },
      { nombre: "dientes de ajo", cantidad: 2, unidad: "ud." },
      { nombre: "aceite de oliva", cantidad: 60, unidad: "ml" },
    ],
  },
  {
    id: 5, nombre: "Flan de horchata", emoji: "🍮", categoria: "Postres",
    minutos: 45, raciones: 6, vegetariana: true,
    ingredientes: [
      { nombre: "horchata", cantidad: 500, unidad: "ml" },
      { nombre: "huevos", cantidad: 4, unidad: "ud." },
      { nombre: "azúcar", cantidad: 100, unidad: "g" },
    ],
  },
  {
    id: 6, nombre: "Fartons caseros", emoji: "🥖", categoria: "Postres",
    minutos: 120, raciones: 8, vegetariana: true,
    ingredientes: [
      { nombre: "harina", cantidad: 500, unidad: "g" },
      { nombre: "leche", cantidad: 125, unidad: "ml" },
      { nombre: "azúcar", cantidad: 100, unidad: "g" },
      { nombre: "levadura fresca", cantidad: 25, unidad: "g" },
    ],
  },
];
