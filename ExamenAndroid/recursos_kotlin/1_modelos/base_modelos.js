// =========================================================================================
// CARPETA DE INFORMACIÓN 1: MODELOS DE DATOS Y ESTADOS (recursos_kotlin/1_modelos/base_modelos.js)
// Enfocada 100% en la práctica real: Datos Escritos + Datos Elegidos (Restaurante) + Híbrido
// + Guardar en Diferentes Listas (listaUrgentes / listaNormales o por categoría)
// =========================================================================================

window.GUIA_CONOCIMIENTO_MODELOS = {
    explicacionCarpetas: {
        modelo: {
            nombre: "modelo",
            comoCrear: "Botón derecho en tu primera carpeta com.example... ➔ New ➔ Package ➔ escribe 'modelo'",
            porQue: "Aquí van todas las fichas de datos (data class, open class, enum class) y el estado de la pantalla (UIState). Prohibido meter funciones @Composable aquí."
        },
        datos: {
            nombre: "datos",
            comoCrear: "Botón derecho en tu primera carpeta com.example... ➔ New ➔ Package ➔ escribe 'datos'",
            porQue: "Aquí va el archivo Datos.kt cuando el enunciado te da listas fijas de opciones (ej. módulos, categorías, extras)."
        },
        ui: {
            nombre: "ui",
            comoCrear: "Ya viene creada (contiene 'theme'). Si sale junto como 'ui.theme', haz Botón derecho en com.example... ➔ New ➔ Package ➔ escribe 'ui'",
            porQue: "Aquí dentro creamos el ViewModel (eligiendo 'Class') y, si queremos separar la pantalla del MainActivity, nuestro archivo de interfaz."
        }
    },

    generarCodigoModelos: function(cfg) {
        const cap = (s) => s.charAt(0).toUpperCase() + s.slice(1);
        const padre = cap(cfg.entidadPadre || "Producto");
        const hija1 = cap(cfg.subtipo1 || "Hamburguesa");
        const hija2 = cap(cfg.subtipo2 || "Pizza");
        const hija3 = cfg.subtipo3 ? cap(cfg.subtipo3) : null;
        const contenedor = cap(cfg.entidadLista || "Pedido");

        let codigo = `// =====================================================================\n`;
        codigo += `// PASO 1.1 - CARPETA "modelo": ${contenedor}Modelos.kt\n`;
        codigo += `// (Puedes poner todas estas clases juntas en un archivo dentro de 'modelo'\n`;
        codigo += `// o crear un archivo para cada una dejando siempre la Línea 1 'package ...' quieta)\n`;
        codigo += `// =====================================================================\n\n`;

        if (cfg.usaHerencia) {
            codigo += `// 1. CLASE PADRE ABIERTA (En la ventanita se elige "Class" y se le añade "open" delante)\n`;
            codigo += `// Igual que Producto.kt en Ud4_Ejercicio (Restaurante DAM)\n`;
            codigo += `open class ${padre}(\n`;
            codigo += `    open val tipoNombre: String\n`;
            codigo += `)\n\n`;

            codigo += `// 2. SUBTIPO 1: ${hija1} (En la ventanita se elige "Data class")\n`;
            codigo += `// Hereda de ${padre} usando los dos puntos ":"\n`;
            codigo += `data class ${hija1}(\n`;
            codigo += `    val opcionElegida: String = "${cfg.op1Hija1 || 'Opción A'}",\n`;
            codigo += `    val conExtra: Boolean = false\n`;
            codigo += `) : ${padre}("${hija1}") {\n`;
            codigo += `    // Sobrescribimos toString() para que al pintarlo en la lista se lea directamente\n`;
            codigo += `    override fun toString(): String {\n`;
            codigo += `        val txtExtra = if (conExtra) "${cfg.txtTrueHija1 || 'Con extra'}" else "${cfg.txtFalseHija1 || 'Sin extra'}"\n`;
            codigo += `        return "$tipoNombre: $opcionElegida ($txtExtra)"\n`;
            codigo += `    }\n`;
            codigo += `}\n\n`;

            codigo += `// 3. SUBTIPO 2: ${hija2} (En la ventanita se elige "Data class")\n`;
            codigo += `data class ${hija2}(\n`;
            codigo += `    val tamanoOtipo: String = "${cfg.op1Hija2 || 'Mediana'}",\n`;
            codigo += `    val modalidadEspecial: Boolean = false\n`;
            codigo += `) : ${padre}("${hija2}") {\n`;
            codigo += `    override fun toString(): String {\n`;
            codigo += `        val txtMod = if (modalidadEspecial) "${cfg.txtTrueHija2 || 'Especial'}" else "${cfg.txtFalseHija2 || 'Normal'}"\n`;
            codigo += `        return "$tipoNombre: $tamanoOtipo ($txtMod)"\n`;
            codigo += `    }\n`;
            codigo += `}\n\n`;

            if (hija3) {
                codigo += `// 4. SUBTIPO 3: ${hija3}\n`;
                codigo += `data class ${hija3}(val detalle: String = "Estándar") : ${padre}("${hija3}")\n\n`;
            }

            codigo += `// ELEMENTO QUE SE GUARDA EN LAS LISTAS: ${contenedor} (En la ventanita se elige "Data class")\n`;
            codigo += `// HÍBRIDO: Combina datos escritos (nombreCliente / nota) + datos elegidos (item: ${padre})\n`;
            codigo += `data class ${contenedor}(\n`;
            codigo += `    val id: Int = 0,\n`;
            codigo += `    val nombreEscrito: String = "", // Dato escrito en OutlinedTextField\n`;
            codigo += `    val item: ${padre},             // Dato elegido (${hija1} o ${hija2})\n`;
            codigo += `    val cantidad: Int = 1,\n`;
            if (cfg.usaPrecio) codigo += `    val precioUnitario: Double = 10.0,\n`;
            if (cfg.usaFecha) codigo += `    val fecha: String = "",\n`;
            codigo += `    val urgente: Boolean = false\n`;
            codigo += `)\n\n`;
        } else {
            codigo += `// 1. FICHA DE DATOS: ${contenedor} (En la ventanita se elige "Data class")\n`;
            codigo += `// Combina datos escritos (titulo, descripcion) y datos elegidos (categoria, urgente)\n`;
            codigo += `data class ${contenedor}(\n`;
            codigo += `    val id: Int = 0,\n`;
            codigo += `    val titulo: String = "",\n`;
            codigo += `    val descripcion: String = "",\n`;
            codigo += `    val categoria: String = "${cfg.op1Hija1 || 'General'}",\n`;
            codigo += `    val cantidad: Int = 1,\n`;
            if (cfg.usaPrecio) codigo += `    val precio: Double = 10.0,\n`;
            if (cfg.usaFecha) codigo += `    val fecha: String = "",\n`;
            codigo += `    val urgente: Boolean = false\n`;
            codigo += `)\n\n`;
        }

        if (cfg.usaFiltro) {
            codigo += `// ENUM PARA LOS BOTONES QUE ELIGEN QUÉ LISTA VER (En la ventanita se elige "Enum class")\n`;
            codigo += `enum class FiltroLista {\n`;
            codigo += `    TODOS,\n`;
            codigo += `    URGENTES,\n`;
            codigo += `    NORMALES\n`;
            codigo += `}\n\n`;
        }

        codigo += `// PIZARRA DE MEMORIA: ${contenedor}UIState (En la ventanita se elige "Data class")\n`;
        codigo += `// ¡IMPORTANTE!: Todas las propiedades llevan "=" con un valor por defecto\n`;
        codigo += `data class ${contenedor}UIState(\n`;
        if (cfg.usaHerencia) {
            codigo += `    // Datos escritos por el usuario en OutlinedTextField:\n`;
            codigo += `    val nombreEscrito: String = "",\n`;
            codigo += `    val cantidadTexto: String = "1",\n`;
            codigo += `    // Datos elegidos por el usuario (RadioButton / Checkbox / Switch / Dropdown):\n`;
            codigo += `    val tipoElegido: String = "${hija1}",\n`;
            codigo += `    val opcionHija1: String = "${cfg.op1Hija1 || 'Ternera'}",\n`;
            codigo += `    val extraHija1: Boolean = false,\n`;
            codigo += `    val opcionHija2: String = "${cfg.op1Hija2 || 'Mediana'}",\n`;
            codigo += `    val extraHija2: Boolean = false,\n`;
        } else {
            codigo += `    // Datos escritos por el usuario en OutlinedTextField:\n`;
            codigo += `    val titulo: String = "",\n`;
            codigo += `    val descripcion: String = "",\n`;
            codigo += `    val cantidadTexto: String = "1",\n`;
            codigo += `    // Datos elegidos por el usuario:\n`;
            codigo += `    val categoriaElegida: String = "${cfg.op1Hija1 || 'General'}",\n`;
        }
        if (cfg.usaPrecio) codigo += `    val precioTexto: String = "10.0",\n`;
        if (cfg.usaBuscador) codigo += `    val textoBusqueda: String = "",\n`;
        if (cfg.usaSetExtras) codigo += `    val extrasSeleccionados: Set<String> = emptySet(),\n`;
        codigo += `    val esUrgente: Boolean = false,\n`;

        if (cfg.usaMultiplesListas !== false) {
            codigo += `    // DIFERENTES LISTAS EN EL UISTATE (Para clasificar cada elemento según su tipo o urgencia):\n`;
            codigo += `    val listaUrgentes: List<${contenedor}> = emptyList(), // Lista 1: Solo los urgentes\n`;
            codigo += `    val listaNormales: List<${contenedor}> = emptyList(), // Lista 2: Solo los normales\n`;
            if (cfg.usaHerencia) {
                codigo += `    val lista${hija1}: List<${contenedor}> = emptyList(), // Lista 3 (Opcional): Solo ${hija1}\n`;
                codigo += `    val lista${hija2}: List<${contenedor}> = emptyList(), // Lista 4 (Opcional): Solo ${hija2}\n`;
            }
        } else {
            codigo += `    val listaElementos: List<${contenedor}> = emptyList(),\n`;
        }

        if (cfg.usaFiltro) codigo += `    val filtroActual: FiltroLista = FiltroLista.TODOS,\n`;
        codigo += `    val hayError: Boolean = false\n`;
        codigo += `)`;

        return codigo;
    }
};
