// =========================================================================================
// CARPETA DE INFORMACIÓN 2: VIEWMODELS Y CLASIFICACIÓN EN DIFERENTES LISTAS
// (recursos_kotlin/2_viewmodels/base_viewmodels.js)
// Enfocada en recoger datos escritos + datos elegidos y clasificarlos en diferentes listas
// =========================================================================================

window.GUIA_CONOCIMIENTO_VIEWMODELS = {
    generarCodigoViewModel: function(cfg) {
        const cap = (s) => s.charAt(0).toUpperCase() + s.slice(1);
        const padre = cap(cfg.entidadPadre || "Producto");
        const hija1 = cap(cfg.subtipo1 || "Hamburguesa");
        const hija2 = cap(cfg.subtipo2 || "Pizza");
        const contenedor = cap(cfg.entidadLista || "Pedido");

        let codigo = `// =====================================================================\n`;
        codigo += `// PASO 1.3 - CARPETA "ui": ${contenedor}ViewModel.kt\n`;
        codigo += `// (Créalo con Botón derecho en la carpeta "ui" ➔ New ➔ Kotlin Class/File ➔ elige "Class")\n`;
        codigo += `// =====================================================================\n\n`;

        if (cfg.usaFecha) {
            codigo += `import android.os.Build\n`;
            codigo += `import androidx.annotation.RequiresApi\n`;
            codigo += `import java.time.LocalDate\n`;
        }
        codigo += `import androidx.lifecycle.ViewModel\n`;
        codigo += `import kotlinx.coroutines.flow.MutableStateFlow\n`;
        codigo += `import kotlinx.coroutines.flow.StateFlow\n`;
        codigo += `import kotlinx.coroutines.flow.asStateFlow\n`;
        codigo += `import kotlinx.coroutines.flow.update\n`;
        codigo += `// (Pulsa Alt + Enter sobre ${contenedor}UIState o ${contenedor} para importar tu carpeta modelo)\n\n`;

        codigo += `class ${contenedor}ViewModel : ViewModel() {\n\n`;
        codigo += `    // 1. LAS 2 LÍNEAS OBLIGATORIAS DEL STATEFLOW (Pizarra privada y pública)\n`;
        codigo += `    private val _uiState = MutableStateFlow(${contenedor}UIState())\n`;
        codigo += `    val uiState: StateFlow<${contenedor}UIState> = _uiState.asStateFlow()\n\n`;

        codigo += `    // 2. FUNCIONES PARA RECOGER LOS DATOS ESCRITOS Y LOS DATOS ELEGIDOS\n`;
        if (cfg.usaHerencia) {
            codigo += `    fun cambiarNombreEscrito(v: String) = _uiState.update { it.copy(nombreEscrito = v, hayError = false) }\n`;
            codigo += `    fun cambiarTipo(nuevo: String) = _uiState.update { it.copy(tipoElegido = nuevo) }\n`;
            codigo += `    fun cambiarOpcionHija1(v: String) = _uiState.update { it.copy(opcionHija1 = v) }\n`;
            codigo += `    fun cambiarExtraHija1(v: Boolean) = _uiState.update { it.copy(extraHija1 = v) }\n`;
            codigo += `    fun cambiarOpcionHija2(v: String) = _uiState.update { it.copy(opcionHija2 = v) }\n`;
            codigo += `    fun cambiarExtraHija2(v: Boolean) = _uiState.update { it.copy(extraHija2 = v) }\n`;
        } else {
            codigo += `    fun cambiarTitulo(v: String) = _uiState.update { it.copy(titulo = v, hayError = false) }\n`;
            codigo += `    fun cambiarDescripcion(v: String) = _uiState.update { it.copy(descripcion = v) }\n`;
            codigo += `    fun cambiarCategoria(v: String) = _uiState.update { it.copy(categoriaElegida = v) }\n`;
        }
        codigo += `    fun cambiarCantidad(v: String) = _uiState.update { it.copy(cantidadTexto = v) }\n`;
        if (cfg.usaPrecio) codigo += `    fun cambiarPrecio(v: String) = _uiState.update { it.copy(precioTexto = v) }\n`;
        if (cfg.usaBuscador) codigo += `    fun cambiarBusqueda(v: String) = _uiState.update { it.copy(textoBusqueda = v) }\n`;
        codigo += `    fun cambiarUrgente(v: Boolean) = _uiState.update { it.copy(esUrgente = v) }\n`;
        if (cfg.usaFiltro) codigo += `    fun cambiarFiltro(f: FiltroLista) = _uiState.update { it.copy(filtroActual = f) }\n`;

        if (cfg.usaSetExtras) {
            codigo += `\n    // Añadir o quitar un extra dentro del Set<String> sin duplicados\n`;
            codigo += `    fun alternarExtra(extra: String) {\n`;
            codigo += `        _uiState.update { actual ->\n`;
            codigo += `            val nuevoSet = if (actual.extrasSeleccionados.contains(extra)) actual.extrasSeleccionados - extra\n`;
            codigo += `                           else actual.extrasSeleccionados + extra\n`;
            codigo += `            actual.copy(extrasSeleccionados = nuevoSet)\n`;
            codigo += `        }\n`;
            codigo += `    }\n`;
        }

        codigo += `\n    // 3. FUNCIÓN PARA CREAR EL OBJETO Y GUARDARLO EN DIFERENTES LISTAS SEGÚN SUS DATOS\n`;
        codigo += `    // (Cumple la regla de clase de que la UI nunca instancie objetos directamente)\n`;
        if (cfg.usaFecha) codigo += `    @RequiresApi(Build.VERSION_CODES.O)\n`;
        codigo += `    fun insertar${contenedor}() {\n`;
        codigo += `        _uiState.update { actual ->\n`;
        codigo += `            // Convertimos texto numérico de forma segura para que no crashee si está vacío\n`;
        codigo += `            val cantSegura = actual.cantidadTexto.toIntOrNull() ?: 1\n`;
        if (cfg.usaPrecio) codigo += `            val precioSeguro = actual.precioTexto.toDoubleOrNull() ?: 10.0\n`;

        if (cfg.usaHerencia) {
            codigo += `            // Creamos el subtipo correspondiente según lo elegido en el formulario\n`;
            codigo += `            val objetoCreado: ${padre} = if (actual.tipoElegido == "${hija1}") {\n`;
            codigo += `                ${hija1}(opcionElegida = actual.opcionHija1, conExtra = actual.extraHija1)\n`;
            codigo += `            } else {\n`;
            codigo += `                ${hija2}(tamanoOtipo = actual.opcionHija2, modalidadEspecial = actual.extraHija2)\n`;
            codigo += `            }\n\n`;
            codigo += `            val totalActual = ${cfg.usaMultiplesListas !== false ? '(actual.listaUrgentes.size + actual.listaNormales.size)' : 'actual.listaElementos.size'}\n`;
            codigo += `            val nuevo = ${contenedor}(\n`;
            codigo += `                id = totalActual + 1,\n`;
            codigo += `                nombreEscrito = actual.nombreEscrito.ifBlank { "Cliente #\${totalActual + 1}" },\n`;
            codigo += `                item = objetoCreado,\n`;
            codigo += `                cantidad = cantSegura,\n`;
            if (cfg.usaPrecio) codigo += `                precioUnitario = precioSeguro,\n`;
            if (cfg.usaFecha) codigo += `                fecha = LocalDate.now().toString(),\n`;
            codigo += `                urgente = actual.esUrgente\n`;
            codigo += `            )\n`;
        } else {
            codigo += `            if (actual.titulo.isBlank()) return@update actual.copy(hayError = true)\n\n`;
            codigo += `            val totalActual = ${cfg.usaMultiplesListas !== false ? '(actual.listaUrgentes.size + actual.listaNormales.size)' : 'actual.listaElementos.size'}\n`;
            codigo += `            val nuevo = ${contenedor}(\n`;
            codigo += `                id = totalActual + 1,\n`;
            codigo += `                titulo = actual.titulo,\n`;
            codigo += `                descripcion = actual.descripcion,\n`;
            codigo += `                categoria = actual.categoriaElegida,\n`;
            codigo += `                cantidad = cantSegura,\n`;
            if (cfg.usaPrecio) codigo += `                precio = precioSeguro,\n`;
            if (cfg.usaFecha) codigo += `                fecha = LocalDate.now().toString(),\n`;
            codigo += `                urgente = actual.esUrgente\n`;
            codigo += `            )\n`;
        }

        if (cfg.usaMultiplesListas !== false) {
            codigo += `\n            // CLASIFICAMOS Y GUARDAMOS EN DIFERENTES LISTAS SEGÚN SEA URGENTE O NORMAL\n`;
            codigo += `            // (Y si hay herencia, también lo metemos en la lista de su subtipo ${hija1} o ${hija2})\n`;
            codigo += `            val nuevasUrgentes = if (nuevo.urgente) actual.listaUrgentes + nuevo else actual.listaUrgentes\n`;
            codigo += `            val nuevasNormales = if (!nuevo.urgente) actual.listaNormales + nuevo else actual.listaNormales\n`;
            if (cfg.usaHerencia) {
                codigo += `            val nuevas${hija1} = if (actual.tipoElegido == "${hija1}") actual.lista${hija1} + nuevo else actual.lista${hija1}\n`;
                codigo += `            val nuevas${hija2} = if (actual.tipoElegido == "${hija2}") actual.lista${hija2} + nuevo else actual.lista${hija2}\n`;
            }
            codigo += `\n            actual.copy(\n`;
            codigo += `                listaUrgentes = nuevasUrgentes,\n`;
            codigo += `                listaNormales = nuevasNormales,\n`;
            if (cfg.usaHerencia) {
                codigo += `                lista${hija1} = nuevas${hija1},\n`;
                codigo += `                lista${hija2} = nuevas${hija2},\n`;
                codigo += `                nombreEscrito = "",\n`;
            } else {
                codigo += `                titulo = "",\n`;
                codigo += `                descripcion = "",\n`;
            }
            codigo += `                cantidadTexto = "1",\n`;
            codigo += `                esUrgente = false,\n`;
            codigo += `                hayError = false\n`;
            codigo += `            )\n`;
        } else {
            codigo += `\n            actual.copy(\n`;
            codigo += `                listaElementos = actual.listaElementos + nuevo,\n`;
            if (!cfg.usaHerencia) codigo += `                titulo = "",\n                descripcion = "",\n`;
            else codigo += `                nombreEscrito = "",\n`;
            codigo += `                cantidadTexto = "1",\n`;
            codigo += `                esUrgente = false,\n`;
            codigo += `                hayError = false\n`;
            codigo += `            )\n`;
        }

        codigo += `        }\n`;
        codigo += `    }\n`;

        if (cfg.usaBorrar) {
            codigo += `\n    // 4. BORRAR O MOVER UN ELEMENTO ENTRE LAS DIFERENTES LISTAS\n`;
            codigo += `    fun eliminarElemento(item: ${contenedor}) {\n`;
            if (cfg.usaMultiplesListas !== false) {
                codigo += `        _uiState.update { actual ->\n`;
                codigo += `            actual.copy(\n`;
                codigo += `                listaUrgentes = actual.listaUrgentes - item,\n`;
                codigo += `                listaNormales = actual.listaNormales - item\n`;
                codigo += `            )\n`;
                codigo += `        }\n`;
            } else {
                codigo += `        _uiState.update { actual -> actual.copy(listaElementos = actual.listaElementos - item) }\n`;
            }
            codigo += `    }\n`;
        }

        codigo += `}`;
        return codigo;
    }
};
