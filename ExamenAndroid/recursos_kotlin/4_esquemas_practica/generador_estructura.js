// =========================================================================================
// CARPETA DE INFORMACIÓN 4: ASISTENTE DE ESTRUCTURA + RELACIÓN CON EJERCICIOS DE CLASE
// (recursos_kotlin/4_esquemas_practica/generador_estructura.js)
// Enfocado 100% en ejercicios típicos de Kotlin + Compose:
//   1) Datos Escritos (OutlinedTextField)
//   2) Datos Elegidos (Restaurante DAM: RadioButton / Checkbox / Switch / DropdownMenu + when)
//   3) Híbrido (Escritos + Elegidos)
//   4) Guardarlo en DIFERENTES LISTAS dentro del UIState (ej. listaUrgentes y listaNormales)
// =========================================================================================

window.DOMINIOS_PRACTICA = [
    {
        keywords: ["restaurante", "hamburguesa", "pizza", "comida", "plato", "comanda", "bebida", "menu"],
        nombreDominio: "Restaurante / Comandas (Híbrido Escrito + Elegido)",
        entidadPadre: "Producto",
        subtipo1: "Hamburguesa",
        subtipo2: "Pizza",
        entidadLista: "Pedido",
        op1Hija1: "Ternera",
        op2Hija1: "Pollo",
        txtTrueHija1: "Con queso",
        txtFalseHija1: "Sin queso",
        op1Hija2: "Mediana",
        txtTrueHija2: "Romana",
        txtFalseHija2: "Margarita"
    },
    {
        keywords: ["taller", "coche", "moto", "vehiculo", "camion", "reparacion", "averia", "garaje", "concesionario"],
        nombreDominio: "Taller Mecánico / Concesionario",
        entidadPadre: "Vehiculo",
        subtipo1: "Coche",
        subtipo2: "Moto",
        entidadLista: "Reparacion",
        op1Hija1: "Diésel",
        op2Hija1: "Gasolina",
        txtTrueHija1: "Con climatizador",
        txtFalseHija1: "Sin climatizador",
        op1Hija2: "125cc",
        txtTrueHija2: "Carenada",
        txtFalseHija2: "Naked"
    },
    {
        keywords: ["tienda", "informatica", "portatil", "movil", "ordenador", "tablet", "dispositivo", "compra", "venta"],
        nombreDominio: "Tienda de Informática / Electrónica",
        entidadPadre: "Dispositivo",
        subtipo1: "Portatil",
        subtipo2: "Movil",
        entidadLista: "Compra",
        op1Hija1: "Intel i7",
        op2Hija1: "Ryzen 7",
        txtTrueHija1: "Con ratón",
        txtFalseHija1: "Sin ratón",
        op1Hija2: "256GB",
        txtTrueHija2: "Con 5G",
        txtFalseHija2: "Solo 4G"
    },
    {
        keywords: ["clinica", "veterinario", "mascota", "perro", "gato", "animal", "paciente", "cita", "hospital", "medico"],
        nombreDominio: "Clínica Veterinaria / Hospital",
        entidadPadre: "Paciente",
        subtipo1: "Perro",
        subtipo2: "Gato",
        entidadLista: "Cita",
        op1Hija1: "Raza Grande",
        op2Hija1: "Raza Pequeña",
        txtTrueHija1: "Vacunado",
        txtFalseHija1: "Sin vacunar",
        op1Hija2: "Común Europeo",
        txtTrueHija2: "De interior",
        txtFalseHija2: "De exterior"
    },
    {
        keywords: ["tarea", "asignatura", "modulo", "incidencia", "deberes", "examen", "instituto", "colegio"],
        nombreDominio: "Gestor de Tareas / Incidencias",
        entidadPadre: "Elemento",
        subtipo1: "Practica",
        subtipo2: "Examen",
        entidadLista: "Tarea",
        op1Hija1: "AD",
        op2Hija1: "PMDM",
        txtTrueHija1: "Entregada",
        txtFalseHija1: "Pendiente",
        op1Hija2: "DI",
        txtTrueHija2: "Recuperación",
        txtFalseHija2: "Ordinaria"
    },
    {
        keywords: ["biblioteca", "libro", "revista", "prestamo", "alquiler", "pelicula", "serie", "cine"],
        nombreDominio: "Biblioteca / Videoclub",
        entidadPadre: "Publicacion",
        subtipo1: "Libro",
        subtipo2: "Revista",
        entidadLista: "Prestamo",
        op1Hija1: "Tapa dura",
        op2Hija1: "Bolsillo",
        txtTrueHija1: "Edición ilustrada",
        txtFalseHija1: "Edición normal",
        op1Hija2: "Mensual",
        txtTrueHija2: "Con regalo",
        txtFalseHija2: "Sin regalo"
    }
];

window.ASISTENTE_ESTRUCTURA = {
    analizarEnunciado: function(textoUsuario, overrides) {
        const txt = (textoUsuario || "").toLowerCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "");

        // 1. Detectar el dominio que mejor encaja
        let dominio = window.DOMINIOS_PRACTICA[0];
        let maxMatches = 0;
        window.DOMINIOS_PRACTICA.forEach(d => {
            let m = 0;
            d.keywords.forEach(k => { if (txt.includes(k)) m++; });
            if (m > maxMatches) { maxMatches = m; dominio = d; }
        });

        // 2. Detectar qué características pide el enunciado
        const usaHerencia = overrides?.usaHerencia !== undefined ? overrides.usaHerencia :
            (txt.includes("herencia") || txt.includes("subtipo") || txt.includes("tipos de") ||
             txt.includes("hamburguesa") || txt.includes("pizza") || txt.includes("coche") ||
             txt.includes("moto") || txt.includes("portatil") || txt.includes("perro") ||
             txt.includes("when") || txt.includes("segun el") || txt.includes("dependiendo de") ||
             txt.includes("hibrido") || (maxMatches >= 2 && !txt.includes("sin herencia")));

        // Por defecto activamos guardar en diferentes listas porque el profesor dijo que caerá guardar en diferentes listas
        const usaMultiplesListas = overrides?.usaMultiplesListas !== undefined ? overrides.usaMultiplesListas :
            (!txt.includes("una sola lista"));

        const usaFiltro = overrides?.usaFiltro !== undefined ? overrides.usaFiltro :
            (txt.includes("filtr") || txt.includes("urgent") || txt.includes("normal") || txt.includes("todos") || txt.includes("listas") || txt.length < 15);

        const usaGrid = overrides?.usaGrid !== undefined ? overrides.usaGrid :
            (txt.includes("grid") || txt.includes("cuadricula") || txt.includes("columnas") || txt.includes("2 columnas") || txt.includes("3 columnas"));

        const usaDropdown = overrides?.usaDropdown !== undefined ? overrides.usaDropdown :
            (txt.includes("dropdown") || txt.includes("desplegable") || txt.includes("menu desplegable") || txt.includes("spinner"));

        const usaDesplegableCard = overrides?.usaDesplegableCard !== undefined ? overrides.usaDesplegableCard :
            (txt.includes("expand") || txt.includes("ver mas") || txt.includes("flecha") || txt.includes("mostrar mas") || txt.includes("ocultar") || txt.includes("capital"));

        const usaSetExtras = overrides?.usaSetExtras !== undefined ? overrides.usaSetExtras :
            (txt.includes("varios extras") || txt.includes("ingredientes") || txt.includes("multiples checkbox") || txt.includes("set"));

        const usaPrecio = overrides?.usaPrecio !== undefined ? overrides.usaPrecio :
            (txt.includes("precio") || txt.includes("iva") || txt.includes("euro") || txt.includes("total") || txt.includes("coste") || txt.includes("moneda") || txt.includes("carrito"));

        const usaFecha = overrides?.usaFecha !== undefined ? overrides.usaFecha :
            (txt.includes("fecha") || txt.includes("localdate") || txt.includes("hoy") || txt.includes("dia"));

        const usaBorrar = overrides?.usaBorrar !== undefined ? overrides.usaBorrar :
            (txt.includes("borrar") || txt.includes("eliminar") || txt.includes("papelera") || txt.includes("quitar") || txt.includes("contador"));

        const usaBuscador = overrides?.usaBuscador !== undefined ? overrides.usaBuscador :
            (txt.includes("buscar") || txt.includes("buscador") || txt.includes("busqueda"));

        const cfg = {
            ...dominio,
            usaHerencia,
            usaMultiplesListas,
            usaFiltro,
            usaGrid,
            usaDropdown,
            usaDesplegableCard,
            usaSetExtras,
            usaPrecio,
            usaFecha,
            usaBorrar,
            usaBuscador,
            usaCantidad: true
        };

        if (overrides?.entidadPadre) cfg.entidadPadre = overrides.entidadPadre;
        if (overrides?.subtipo1) cfg.subtipo1 = overrides.subtipo1;
        if (overrides?.subtipo2) cfg.subtipo2 = overrides.subtipo2;
        if (overrides?.entidadLista) cfg.entidadLista = overrides.entidadLista;

        return {
            config: cfg,
            guiaPensamientoHTML: this.generarGuiaPensamientoHTML(cfg),
            codigoModelos: window.GUIA_CONOCIMIENTO_MODELOS.generarCodigoModelos(cfg),
            codigoViewModel: window.GUIA_CONOCIMIENTO_VIEWMODELS.generarCodigoViewModel(cfg),
            codigoUI: window.GUIA_CONOCIMIENTO_UI.generarCodigoUI(cfg)
        };
    },

    generarGuiaPensamientoHTML: function(c) {
        return `
        <div style="margin-bottom:14px;">
            <strong style="font-size:1.08rem; color:#38bdf8;">🧠 CÓMO PENSAR Y ESTRUCTURAR ESTE EJERCICIO PASO A PASO (${c.nombreDominio})</strong>
            <p style="color:#cbd5e1; font-size:0.92rem; margin-top:4px;">
                Enfocado a la pista de clase: <b>Datos Escritos + Datos Elegidos (Híbrido) + Guardar en Diferentes Listas</b>. Cada sub-número del Paso 1 es una carpeta distinta:
            </p>
        </div>

        <div style="display:grid; grid-template-columns:repeat(auto-fit, minmax(250px, 1fr)); gap:12px; margin-top:10px;">
            <!-- PASO 1.1: CARPETA MODELO -->
            <div style="background:#090d16; border:1px solid #334155; border-left:5px solid #38bdf8; border-radius:8px; padding:12px;">
                <strong style="color:#38bdf8; display:block; margin-bottom:6px;">📁 PASO 1.1: Carpeta <code>modelo</code></strong>
                <div style="font-size:0.88rem; color:#e2e8f0;">
                    <b>¿Qué pienso aquí?:</b> "¿Qué datos son escritos, cuáles elegidos y en qué listas se guardan?"<br>
                    ${c.usaHerencia
                        ? `• Hay varios subtipos elegibles (<b>${c.subtipo1}</b> y <b>${c.subtipo2}</b>):<br>
                           1) <code>${c.entidadPadre}.kt</code> (elijo <b>Class</b> + <code>open</code>).<br>
                           2) <code>${c.subtipo1}.kt</code> y <code>${c.subtipo2}.kt</code> (<b>Data class</b>).<br>
                           3) <code>${c.entidadLista}.kt</code> (<b>Data class</b> híbrida: guarda texto escrito + el <code>${c.entidadPadre}</code> elegido).`
                        : `• Solo hay 1 tipo de ficha: creo <code>${c.entidadLista}.kt</code> (<b>Data class</b> con los textos escritos y las opciones elegidas).`
                    }<br>
                    • En <code>${c.entidadLista}UIState.kt</code> (<b>Data class</b>) declaro <b>diferentes listas</b>: <code>listaUrgentes</code> y <code>listaNormales</code>${c.usaHerencia ? ` (y <code>lista${c.subtipo1}</code> / <code>lista${c.subtipo2}</code>)` : ''}.
                    <div style="margin-top:8px; padding:6px; background:#1e1b4b; border-radius:6px; color:#a5b4fc; font-size:0.82rem;">
                        🔗 <b>Relación con clase:</b> Fusión de <b>Ud4_Ejercicio (Restaurante DAM)</b> + <b>TareaDeCasa</b>.
                    </div>
                </div>
            </div>

            <!-- PASO 1.2: CARPETA DATOS -->
            <div style="background:#090d16; border:1px solid #334155; border-left:5px solid #f59e0b; border-radius:8px; padding:12px;">
                <strong style="color:#f59e0b; display:block; margin-bottom:6px;">📁 PASO 1.2: Carpeta <code>datos</code></strong>
                <div style="font-size:0.88rem; color:#e2e8f0;">
                    <b>¿Qué pienso aquí?:</b> "¿Me dan listas fijas para los RadioButtons o Dropdowns?"<br>
                    • Si el enunciado te da opciones fijas (ej. módulos, tamaños, tipos de carne), puedes crear <code>Datos.kt</code> (elijo <b>File</b>) con <code>val opciones = listOf(...)</code>, o un <code>Enum class</code> en <code>modelo</code>.
                    <div style="margin-top:8px; padding:6px; background:#1e1b4b; border-radius:6px; color:#a5b4fc; font-size:0.82rem;">
                        🔗 <b>Relación con clase:</b> Igual que <code>Datos.kt</code> en <b>Ud4_EjercicioTarea</b>.
                    </div>
                </div>
            </div>

            <!-- PASO 1.3: CARPETA UI (VIEWMODEL) -->
            <div style="background:#090d16; border:1px solid #334155; border-left:5px solid #10b981; border-radius:8px; padding:12px;">
                <strong style="color:#10b981; display:block; margin-bottom:6px;">📁 PASO 1.3: Carpeta <code>ui</code> (ViewModel)</strong>
                <div style="font-size:0.88rem; color:#e2e8f0;">
                    <b>¿Qué pienso aquí?:</b> "¿Cómo clasifico el objeto en las diferentes listas?"<br>
                    • Creo <code>${c.entidadLista}ViewModel.kt</code> (elijo <b>Class</b>).<br>
                    • En <code>insertar${c.entidadLista}()</code> fabrico el objeto <b>DENTRO del ViewModel</b> y con un <code>if (nuevo.urgente)</code> lo sumo a <code>listaUrgentes + nuevo</code> o a <code>listaNormales + nuevo</code>.
                    <div style="margin-top:8px; padding:6px; background:#1e1b4b; border-radius:6px; color:#a5b4fc; font-size:0.82rem;">
                        🔗 <b>Relación con clase:</b> Igual que <code>guardarTarea()</code> en <b>TareaDeCasa</b> + clasificación en varias listas.
                    </div>
                </div>
            </div>

            <!-- PASO 1.4: PANTALLA MAINACTIVITY -->
            <div style="background:#090d16; border:1px solid #334155; border-left:5px solid #f472b6; border-radius:8px; padding:12px;">
                <strong style="color:#f472b6; display:block; margin-bottom:6px;">📱 PASO 1.4: <code>MainActivity.kt</code> (Pantalla)</strong>
                <div style="font-size:0.88rem; color:#e2e8f0;">
                    <b>¿Cómo divido la pantalla en 3 pisos?:</b><br>
                    • <b>Piso 1 (Arriba):</b> Cajas escritas (<code>OutlinedTextField</code>) + Opciones elegidas (${c.usaDropdown ? 'DropdownMenu' : 'RadioButton'}${c.usaHerencia ? ' + bloque <code>when</code>' : ''}).<br>
                    • <b>Piso 2 (Medio):</b> 3 botones para elegir qué lista ver (para "Todos" unes las listas con <code>state.listaUrgentes + state.listaNormales</code>).<br>
                    • <b>Piso 3 (Abajo):</b> ${c.usaGrid ? '<code>LazyVerticalGrid</code>' : '<code>LazyColumn</code> con <code>Modifier.weight(1f)</code>'}.
                    <div style="margin-top:8px; padding:6px; background:#1e1b4b; border-radius:6px; color:#a5b4fc; font-size:0.82rem;">
                        🔗 <b>Relación con clase:</b> Formulario de <b>Ud4_Ejercicio</b> + Cajas de <b>Ud4_EjercicioTarea</b> + Tarjetas de <b>TareaDeCasa</b>.
                    </div>
                </div>
            </div>
        </div>
        `;
    }
};
