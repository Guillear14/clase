// =========================================================================================
// BUSCADOR GENERAL DE PRÁCTICAS (recursos_kotlin/buscador_total.js)
// Busca al instante cualquier componente, atributo, duda de diseño, lógica de ViewModel,
// manejo de múltiples listas o ejercicio de clase, mostrando explicación + código copiable.
// =========================================================================================

window.BASE_BUSCADOR_TOTAL = [
    {
        titulo: "🔤 Texto como Cabecera, Centrado y con Color Predeterminado",
        tags: "texto text cabecera titulo grande centrado center color predeterminado primary blue red negrita bold headlineLarge headlineMedium textAlign fillMaxWidth",
        pagina: "pagina10_constructor_ui.html",
        nombrePagina: "10. Constructor de Pantalla",
        explicacion: "Para que un Text sea cabecera usa style = MaterialTheme.typography.headlineLarge, para centrarlo pon textAlign = TextAlign.Center junto con Modifier.fillMaxWidth(), y para color predeterminado usa MaterialTheme.colorScheme.primary o Color.Blue / Color.Red.",
        codigo: `Text(
    text = "Título de Cabecera",
    style = MaterialTheme.typography.headlineLarge, // Cabecera grande (o headlineMedium / titleLarge)
    fontWeight = FontWeight.Bold,                   // Letra en negrita
    color = MaterialTheme.colorScheme.primary,      // Color del tema (o Color.Blue, Color.Red, Color.DarkGray)
    textAlign = TextAlign.Center,                   // Centrado horizontal del texto
    modifier = Modifier
        .fillMaxWidth()                             // ¡Obligatorio para que pueda centrarse de lado a lado!
        .padding(vertical = 8.dp)
)`
    },
    {
        titulo: "🖼️+🔤 Poner Imagen y Texto a la misma altura (Uno al lado del otro)",
        tags: "imagen foto texto misma altura lado fila row horizontal centervertically alinear",
        pagina: "pagina10_constructor_ui.html",
        nombrePagina: "10. Constructor de Pantalla",
        explicacion: "Siempre que quieras poner dos o más cosas a la misma altura (en la misma línea horizontal), mételas dentro de un Row con verticalAlignment = Alignment.CenterVertically.",
        codigo: `Row(
    modifier = Modifier.fillMaxWidth().padding(8.dp),
    verticalAlignment = Alignment.CenterVertically // Nivela la foto con el texto a la misma altura
) {
    Image(
        painter = painterResource(R.drawable.mi_foto),
        contentDescription = null,
        modifier = Modifier.size(56.dp)
    )
    Text(
        text = "Texto al lado de la imagen",
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(start = 12.dp)
    )
} // Aquí termina la Row`
    },
    {
        titulo: "🖼️⬇️🖼️ Row con 2 Imágenes dentro de una Column (y Texto al lado)",
        tags: "row fila column columna dos 2 imagenes fotos dentro anidar combinacion estructura",
        pagina: "pagina10_constructor_ui.html",
        nombrePagina: "10. Constructor de Pantalla",
        explicacion: "Para tener en una fila dos fotos que están una encima de otra: abres un Row, dentro metes una Column con las 2 Image, y fuera de esa Column (pero dentro del Row) pones el Texto de la derecha.",
        codigo: `Row(
    modifier = Modifier.fillMaxWidth().padding(8.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.spacedBy(12.dp)
) {
    // 1. A la izquierda: una Column que apila 2 imágenes una encima de otra
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(painter = painterResource(R.drawable.foto1), contentDescription = null, modifier = Modifier.size(48.dp))
        Image(painter = painterResource(R.drawable.foto2), contentDescription = null, modifier = Modifier.size(48.dp))
    } // Aquí termina la Column
    // 2. A la derecha (a la misma altura en el Row): un Texto o otra Column con varios textos
    Column {
        Text(text = "Título a la derecha", fontWeight = FontWeight.Bold)
        Text(text = "Subtítulo debajo del título")
    } // Aquí termina la Column
} // Aquí termina la Row`
    },
    {
        titulo: "↔️ Empujar un Botón o Icono al extremo derecho de una fila (`Spacer` con `weight(1f)`)",
        tags: "spacer weight 1f empujar derecha extremo separar flecha icono boton bandera ud3_ejemplo3",
        pagina: "pagina3_items_complejos.html",
        nombrePagina: "3. Items Complejos (Ud3_Ejemplo3)",
        explicacion: "Dentro de un Row, si pones Spacer(modifier = Modifier.weight(1f)) entre el texto y el botón/icono, el Spacer actúa como un muelle que empuja lo último hasta el borde derecho.",
        codigo: `Row(
    modifier = Modifier.fillMaxWidth().padding(12.dp),
    verticalAlignment = Alignment.CenterVertically
) {
    Image(painter = painterResource(R.drawable.bandera), contentDescription = null, modifier = Modifier.size(48.dp))
    Text(text = "España", fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 10.dp))
    Spacer(modifier = Modifier.weight(1f)) // <-- Muelle que ocupa todo el hueco central
    IconButton(onClick = { abierto = !abierto }) {
        Text(if (abierto) "🔼" else "🔽")
    }
} // Aquí termina la Row`
    },
    {
        titulo: "📂 Guardar datos en DIFERENTES LISTAS dentro del `UIState` (Urgentes / Normales / Por Tipo)",
        tags: "guardar diferentes listas varias dos listas separar clasificar urgentes normales hamburguesas pizzas uistate viewmodel",
        pagina: "pagina9_analizador_enunciados.html#tipo5",
        nombrePagina: "9. Guía por Enunciado (Tipo 5 Estrella)",
        explicacion: "En el UIState declaras varias listas vacías (listaUrgentes, listaNormales). En el ViewModel, al guardar, usas un if/else para sumar el nuevo objeto (+ nuevo) a la lista que le corresponda. Para mostrar 'Todos', unes las listas con el signo '+'.",
        codigo: `// 1. En tu UIState (carpeta modelo):
data class MiUIState(
    val listaUrgentes: List<Pedido> = emptyList(),
    val listaNormales: List<Pedido> = emptyList(),
    val filtroActual: String = "TODOS"
)

// 2. En tu ViewModel (carpeta ui) al pulsar Guardar:
fun guardarPedido() {
    _uiState.update { actual ->
        val nuevo = Pedido(/* ... datos recogidos ... */)
        actual.copy(
            listaUrgentes = if (nuevo.urgente) actual.listaUrgentes + nuevo else actual.listaUrgentes,
            listaNormales = if (!nuevo.urgente) actual.listaNormales + nuevo else actual.listaNormales
        )
    }
}

// 3. En tu Pantalla (MainActivity) para elegir qué lista ver:
val listaMostrada = when (state.filtroActual) {
    "URGENTES" -> state.listaUrgentes
    "NORMALES" -> state.listaNormales
    else -> state.listaUrgentes + state.listaNormales // "+" une las dos listas para ver TODOS
}`
    },
    {
        titulo: "🔄 Mover un elemento de una lista a otra (De `listaUrgentes` a `listaNormales`)",
        tags: "mover cambiar pasar elemento de una lista a otra quitar restar sumar",
        pagina: "pagina9_analizador_enunciados.html#tipo5",
        nombrePagina: "9. Guía por Enunciado (Tipo 5)",
        explicacion: "Para pasar un objeto de una lista A a una lista B, lo restas de la primera con '-' (listaA - item) y lo sumas a la segunda con '+' (listaB + item.copy(...)).",
        codigo: `fun moverEntreListas(item: Pedido) {
    _uiState.update { actual ->
        val cambiado = item.copy(urgente = !item.urgente)
        if (item.urgente) {
            actual.copy(
                listaUrgentes = actual.listaUrgentes - item,     // Lo quitamos de Urgentes
                listaNormales = actual.listaNormales + cambiado  // Lo metemos en Normales
            )
        } else {
            actual.copy(
                listaNormales = actual.listaNormales - item,     // Lo quitamos de Normales
                listaUrgentes = actual.listaUrgentes + cambiado  // Lo metemos en Urgentes
            )
        }
    }
}`
    },
    {
        titulo: "🧬 Herencia: Cuándo elegir `Class` (`open class`) vs `Data class` vs `Enum class`",
        tags: "herencia open class data class enum class file object cuando elegir crear archivo paquete modelo",
        pagina: "pagina9_analizador_enunciados.html#carpetas",
        nombrePagina: "9. Guía por Enunciado (Paso 1.1)",
        explicacion: "Si hay varios subtipos con distintos campos (Hamburguesa y Pizza), el padre es 'Class' con 'open' delante (open class Producto) y las hijas son 'Data class' que heredan con ':'. El UIState siempre es 'Data class'.",
        codigo: `// 1. Clase Padre -> En Android Studio elijo "Class" y le escribo "open" delante:
open class Producto(open val tipoNombre: String)

// 2. Clases Hijas -> En Android Studio elijo "Data class" y pongo ": Producto(...)":
data class Hamburguesa(val carne: String, val conQueso: Boolean) : Producto("Hamburguesa") {
    override fun toString() = "Carne: $carne | \${if (conQueso) "Con queso" else "Sin queso"}"
}

data class Pizza(val tamano: String, val esRomana: Boolean) : Producto("Pizza") {
    override fun toString() = "Tamaño: $tamano | \${if (esRomana) "Romana" else "Margarita"}"
}

// 3. Opciones fijas cerradas -> En Android Studio elijo "Enum class":
enum class Filtro { TODOS, URGENTES, NORMALES }`
    },
    {
        titulo: "🔀 Bloque `when` para cambiar el formulario según lo elegido (Restaurante DAM)",
        tags: "when formulario cambiante dinamico segun tipo elegido radiobutton hamburguesa pizza coche moto ud4_ejercicio",
        pagina: "pagina5_restaurante_practica.html",
        nombrePagina: "5. Caso Restaurante",
        explicacion: "Dentro de tu Column, pon un bloque when (state.tipoElegido) { ... }. Si el usuario marca 'Hamburguesa' se dibujan los controles de hamburguesa; si marca 'Pizza', los de pizza.",
        codigo: `when (state.tipoElegido) {
    "Hamburguesa" -> {
        Row(verticalAlignment = Alignment.CenterVertically) {
            listOf("Ternera", "Pollo").forEach { carne ->
                RadioButton(selected = state.carne == carne, onClick = { vm.setCarne(carne) })
                Text(carne)
            }
            Checkbox(checked = state.conQueso, onCheckedChange = { vm.setQueso(it) })
            Text("Con queso")
        }
    }
    "Pizza" -> {
        Row(verticalAlignment = Alignment.CenterVertically) {
            listOf("Pequeña", "Mediana", "Grande").forEach { tam ->
                RadioButton(selected = state.tamano == tam, onClick = { vm.setTamano(tam) })
                Text(tam)
            }
            Switch(checked = state.esRomana, onCheckedChange = { vm.setRomana(it) })
            Text(if (state.esRomana) "Romana" else "Margarita")
        }
    }
}`
    },
    {
        titulo: "✏️ `OutlinedTextField`: Caja para escribir texto o números + evitar crash con `toIntOrNull()`",
        tags: "outlinedtextfield textfield caja escribir texto numero teclado keyboardoptions keyboardtype tointornull todoubleornull",
        pagina: "pagina7_componentes_iconos_dropdown.html",
        nombrePagina: "7. Componentes UI",
        explicacion: "En el UIState guarda siempre el valor del TextField como String. Luego en el ViewModel conviértelo a número con .toIntOrNull() ?: 1 o .toDoubleOrNull() ?: 0.0 para que no pete si la caja está vacía.",
        codigo: `OutlinedTextField(
    value = state.cantidadTexto,
    onValueChange = { vm.cambiarCantidad(it) },
    label = { Text("Cantidad") },
    singleLine = true,
    isError = state.hayError, // Se pone roja si hayError es true
    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
    modifier = Modifier.fillMaxWidth()
)

// En el ViewModel al guardar:
val cantidadSegura: Int = actual.cantidadTexto.toIntOrNull() ?: 1
val precioSeguro: Double = actual.precioTexto.toDoubleOrNull() ?: 0.0`
    },
    {
        titulo: "🎯 `FocusRequester` y `onFocusChanged` (Trucos de Foco de `Ud4_EjercicioTarea` y `Ud4_Ejemplo2`)",
        tags: "foco focusrequester requestfocus onfocuschanged vaciar borrar cero 0 cursor primera caja",
        pagina: "pagina8_ejercicios_clase.html",
        nombrePagina: "8. Ejercicios de Clase",
        explicacion: "FocusRequester devuelve el cursor a la primera caja al pulsar Insertar. onFocusChanged borra el '0' inicial automáticamente cuando el usuario toca la caja por primera vez.",
        codigo: `// TRUCO 1: Devolver el foco al primer OutlinedTextField tras pulsar el botón Insertar
val focusRequester = remember { FocusRequester() }

OutlinedTextField(
    value = state.titulo,
    onValueChange = { vm.onTituloChange(it) },
    modifier = Modifier.fillMaxWidth().focusRequester(focusRequester)
)
Button(onClick = {
    vm.insertarTarea()
    focusRequester.requestFocus() // Devuelve el cursor arriba
}) { Text("Insertar") }

// TRUCO 2: Borrar el "0" automáticamente al tocar la caja (Ud4_Ejemplo2)
OutlinedTextField(
    value = state.precio,
    onValueChange = { vm.onPrecioChange(it) },
    modifier = Modifier.onFocusChanged { focusState ->
        if (focusState.isFocused && state.precio == "0") vm.onPrecioChange("")
    }
)`
    },
    {
        titulo: "▾ `DropdownMenu`: Cómo hacer un menú desplegable para elegir categoría o producto",
        tags: "dropdown dropdownmenu dropdownmenuitem menu desplegable spinner elegir lista flotante box",
        pagina: "pagina7_componentes_iconos_dropdown.html",
        nombrePagina: "7. Componentes UI",
        explicacion: "Mete siempre el Button y el DropdownMenu juntos dentro de un Box { ... }. Usa una variable local var abierto by remember { mutableStateOf(false) } para abrirlo y cerrarlo.",
        codigo: `var menuAbierto by remember { mutableStateOf(false) }
val opciones = listOf("Hamburguesa", "Pizza", "Ensalada")

Box(modifier = Modifier.fillMaxWidth()) {
    Button(onClick = { menuAbierto = true }, modifier = Modifier.fillMaxWidth()) {
        Text("Seleccionado: \${state.tipoElegido} ▾")
    }
    DropdownMenu(
        expanded = menuAbierto,
        onDismissRequest = { menuAbierto = false }
    ) {
        opciones.forEach { opcion ->
            DropdownMenuItem(
                text = { Text(opcion) },
                onClick = {
                    vm.cambiarTipo(opcion)
                    menuAbierto = false // Cerramos el menú al elegir
                }
            )
        }
    }
}`
    },
    {
        titulo: "📜 `LazyColumn` y Tarjetas `Card` que cambian de color (Rojo Urgente / Verde Normal)",
        tags: "lazycolumn items lista card tarjeta color condicional rojo urgente verde normal weight 1f",
        pagina: "pagina2_columns_lazycolumns.html",
        nombrePagina: "2. Columns y LazyColumns",
        explicacion: "Pon siempre Modifier.weight(1f) al LazyColumn para que no empuje fuera de la pantalla a los botones. Para cambiar el color de la Card usa CardDefaults.cardColors(containerColor = if (item.urgente) ...).",
        codigo: `LazyColumn(
    modifier = Modifier.fillMaxWidth().weight(1f).padding(top = 8.dp)
) {
    items(listaMostrada) { item ->
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (item.urgente) Color(0xFFFFCDD2) else Color(0xFFC8E6C9)
            )
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(text = item.titulo, fontWeight = FontWeight.Bold)
                Text(text = item.descripcion)
            }
        }
    }
}`
    },
    {
        titulo: "📋 `ListItem`: Fila oficial de Material 3 con 4 zonas (`Ud4_EjercicioTarea`)",
        tags: "listitem headlinecontent supportingcontent leadingcontent trailingcontent fila tarea icono urgente",
        pagina: "pagina3_items_complejos.html",
        nombrePagina: "3. Items Complejos",
        explicacion: "El profesor lo usó en Ud4_EjercicioTarea: tiene leadingContent (izquierda), headlineContent (título), supportingContent (subtítulo) y trailingContent (derecha para el icono de urgente).",
        codigo: `ListItem(
    modifier = Modifier.padding(4.dp).border(1.dp, Color.Black),
    leadingContent = { Text(text = tarea.asignatura.name, fontWeight = FontWeight.Bold) },
    headlineContent = { Text(text = tarea.titulo) },
    supportingContent = { Text(text = tarea.descripcion) },
    trailingContent = {
        if (tarea.esUrgente) {
            Icon(
                painter = painterResource(R.drawable.urgente),
                contentDescription = "Urgente",
                modifier = Modifier.size(28.dp)
            )
        }
    }
)`
    },
    {
        titulo: "🔽 Tarjeta Desplegable: Ver más / Ver menos detalles al pulsar (`Ud3_Ejemplo3`)",
        tags: "desplegable expandir contraer ver mas detalles flecha abierto remember mutablestateof ud3_ejemplo3",
        pagina: "pagina3_items_complejos.html",
        nombrePagina: "3. Items Complejos",
        explicacion: "Dentro del @Composable de la tarjeta creas var abierto by remember { mutableStateOf(false) }. Al pulsar el icono o la Card haces abierto = !abierto y debajo pones if (abierto) { ... }.",
        codigo: `@Composable
fun TarjetaExpandible(item: Bandera) {
    var abierto by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth().padding(6.dp).clickable { abierto = !abierto }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(painter = painterResource(item.imagen), contentDescription = null, modifier = Modifier.size(50.dp))
                Text(text = item.nombre, fontWeight = FontWeight.Bold, modifier = Modifier.padding(start = 10.dp))
                Spacer(modifier = Modifier.weight(1f))
                Text(if (abierto) "🔼" else "🔽")
            }
            if (abierto) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp))
                Text(text = "Capital: \${item.capital}")
                Text(text = "Habitantes: \${item.habitantes}")
            }
        }
    }
}`
    },
    {
        titulo: "🏁 `LazyVerticalGrid`: Cuadrícula de 2 o 3 columnas (o Adaptativa)",
        tags: "grid cuadricula lazyverticalgrid gridcells fixed adaptive 2 columnas 3 columnas tabla",
        pagina: "pagina4_grids.html",
        nombrePagina: "4. Grids (Cuadrículas)",
        explicacion: "Funciona exactamente igual que LazyColumn pero añadiendo columns = GridCells.Fixed(2) (para 2 columnas fijas) o GridCells.Adaptive(minSize = 150.dp).",
        codigo: `LazyVerticalGrid(
    columns = GridCells.Fixed(2), // Cambia el 2 por el número de columnas que te pidan
    modifier = Modifier.fillMaxWidth().weight(1f),
    verticalArrangement = Arrangement.spacedBy(8.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp)
) {
    items(listaMostrada) { item ->
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text(text = item.nombre, fontWeight = FontWeight.Bold)
            }
        }
    }
}`
    },
    {
        titulo: "🗑️ Borrar, Subir/Bajar cantidad (`+`/`-`) y Calcular Total en Euros (`NumberFormat`)",
        tags: "borrar eliminar restar cantidad mas menos contador map filter sumof precio iva euros moneda numberformat",
        pagina: "pagina9_analizador_enunciados.html#tipo4",
        nombrePagina: "9. Guía por Enunciado (Tipo 4)",
        explicacion: "Para borrar un ítem de una lista en el ViewModel usa 'actual.lista - item'. Para modificar un ítem dentro de la lista usa '.map { if (it.id == id) it.copy(...) else it }'. Para euros usa NumberFormat.getCurrencyInstance().",
        codigo: `// 1. En el ViewModel: Borrar un elemento de la lista
fun borrarItem(item: LineaPedido) {
    _uiState.update { actual -> actual.copy(lista = actual.lista - item) }
}

// 2. En el ViewModel: Subir o bajar unidades (+1 o -1) de un elemento
fun cambiarUnidades(idBuscado: Int, delta: Int) {
    _uiState.update { actual ->
        actual.copy(
            lista = actual.lista.map { elem ->
                if (elem.id == idBuscado) elem.copy(cantidad = (elem.cantidad + delta).coerceAtLeast(1))
                else elem
            }
        )
    }
}

// 3. En la Pantalla: Sumar el total y formatearlo en Euros (€)
val totalEuros = state.lista.sumOf { it.precio * it.cantidad }
val textoFormateado = java.text.NumberFormat.getCurrencyInstance().format(totalEuros)`
    },
    {
        titulo: "📅 Fecha actual `LocalDate.now()` y anotación `@RequiresApi` (`Ud4_Ejercicio`)",
        tags: "fecha localdate now hoy dia requiresapi version_codes.o restaurante",
        pagina: "pagina5_restaurante_practica.html",
        nombrePagina: "5. Caso Restaurante",
        explicacion: "En Restaurante DAM se usa LocalDate.now() al crear un Pedido. Si Android Studio lo subraya en rojo, pulsa Alt + Enter y elige 'Add @RequiresApi(Build.VERSION_CODES.O) annotation'.",
        codigo: `@androidx.annotation.RequiresApi(android.os.Build.VERSION_CODES.O)
fun agregarPedido() {
    val fechaHoy = java.time.LocalDate.now().toString()
    // ...
}`
    },
    {
        titulo: "🎲 Conjuntos `Set` y `MutableSet` (Marcar varios extras con Checkbox sin duplicados)",
        tags: "set mutableset conjunto sin duplicados varios checkbox extras ingredientes random",
        pagina: "pagina6_colecciones_set.html",
        nombrePagina: "6. Colecciones Set",
        explicacion: "Un Set nunca permite elementos repetidos. Es ideal para guardar varios Checkbox de extras marcados: si ya estaba (.contains) lo quitas con '- extra'; si no estaba, lo añades con '+ extra'.",
        codigo: `// En UIState:
val extrasMarcados: Set<String> = emptySet()

// En ViewModel:
fun alternarExtra(extra: String) {
    _uiState.update { actual ->
        val nuevoSet = if (actual.extrasMarcados.contains(extra)) actual.extrasMarcados - extra
                       else actual.extrasMarcados + extra
        actual.copy(extrasMarcados = nuevoSet)
    }
}`
    },
    {
        titulo: "📐 Alineaciones de `Column` y `Row` (`Alignment` vs `Arrangement`)",
        tags: "alinear centrar column row horizontalalignment verticalalignment horizontalarrangement verticalarrangement spacebetween spacedby",
        pagina: "pagina2_columns_lazycolumns.html",
        nombrePagina: "2. Columns y LazyColumns",
        explicacion: "En Column: horizontalAlignment = Alignment.CenterHorizontally centra a lo ancho, y verticalArrangement = Arrangement.spacedBy(8.dp) separa en vertical. En Row: verticalAlignment = Alignment.CenterVertically nivela la fila.",
        codigo: `// COLUMN centrada horizontalmente y con 8.dp de separación entre pisos:
Column(
    modifier = Modifier.fillMaxSize().padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.spacedBy(8.dp)
) { /* ... */ } // Aquí termina la Column

// ROW con elementos nivelados a la misma altura y separados a los extremos:
Row(
    modifier = Modifier.fillMaxWidth(),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween
) { /* ... */ } // Aquí termina la Row`
    },
    {
        titulo: "🧠 Plantilla Base de `ViewModel` + `StateFlow` + `collectAsState()` (Paso 1.3)",
        tags: "viewmodel stateflow mutablestateflow asstateflow collectasstate update copy mvvm estructura",
        pagina: "pagina1_estructura_mvvm.html",
        nombrePagina: "1. Estructura MVVM",
        explicacion: "Todo ViewModel de práctica hereda de : ViewModel(), tiene las 2 líneas de _uiState y uiState, y modifica los datos con _uiState.update { it.copy(...) }. En la UI se lee con val state by vm.uiState.collectAsState().",
        codigo: `class PedidoViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(PedidoUIState())
    val uiState: StateFlow<PedidoUIState> = _uiState.asStateFlow()

    fun cambiarTexto(nuevo: String) {
        _uiState.update { actual -> actual.copy(texto = nuevo) }
    }
}

// Y al principio de tu @Composable en MainActivity.kt:
@Composable
fun PantallaPrincipal(modifier: Modifier = Modifier, vm: PedidoViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()
    // ...
}`
    },
    {
        titulo: "🍔🍕 2 Columnas Lado a Lado con `VerticalDivider` (Estilo Restaurante DAM)",
        tags: "2 columnas verticaldivider card row weight 1f restaurante 2 cols hamburguesa pizza pantalla dividida",
        pagina: "pagina11_combinaciones_pantallas_y_plantillas.html#plantilla-b",
        nombrePagina: "11. Plantillas + Combinaciones",
        explicacion: "Dentro de una Card pones un Row(height(IntrinsicSize.Min)) con dos Column(modifier = Modifier.weight(1f)) y un VerticalDivider en medio.",
        codigo: `Card(modifier = Modifier.fillMaxWidth()) {
    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
        Column(modifier = Modifier.weight(1f).padding(10.dp)) {
            // Zona Izquierda (Ej: Hamburguesas)
        } // Aquí termina la Column
        VerticalDivider(modifier = Modifier.padding(vertical = 8.dp), thickness = 1.dp)
        Column(modifier = Modifier.weight(1f).padding(10.dp)) {
            // Zona Derecha (Ej: Pizzas)
        } // Aquí termina la Column
    } // Aquí termina la Row
}`
    },
    {
        titulo: "🔽 Desplegable Inline (Acordeón `▲ / ▼` con `clickable` y `remember`)",
        tags: "desplegable inline acordeon clickable flecha abrir cerrar remember mutablestateof hamburguesaAbierta pizzaAbierta",
        pagina: "pagina11_combinaciones_pantallas_y_plantillas.html#todas-combinaciones",
        nombrePagina: "11. Plantillas + Combinaciones",
        explicacion: "Declaras var abierto by remember { mutableStateOf(false) }, haces un Row clickable que invierte el booleano y muestras el contenido dentro de if (abierto) { ... }.",
        codigo: `var hamburguesaAbierta by remember { mutableStateOf(false) }

Row(
    verticalAlignment = Alignment.CenterVertically,
    modifier = Modifier.clickable { hamburguesaAbierta = !hamburguesaAbierta }
) {
    Text(stringResource(id = R.string.hamburguesa), fontWeight = FontWeight.Bold)
    Text(if (hamburguesaAbierta) " ▲" else " ▼")
} // Aquí termina la Row
if (hamburguesaAbierta) {
    // Imagen + bandera + RadioButton + Checkbox...
}`
    },
    {
        titulo: "📋 Mostrar Pedidos con `List<Producto>` (`when (prod) { is Hamburguesa -> ... is Pizza -> ... }`)",
        tags: "mostrar pedidos lazycolumn list producto when is hamburguesa pizza herencia card pedido",
        pagina: "pagina11_combinaciones_pantallas_y_plantillas.html#plantilla-b",
        nombrePagina: "11. Plantillas + Combinaciones",
        explicacion: "Dentro del LazyColumn de Pedido, recorres pedido.productos.forEach y usas when(prod) { is Hamburguesa -> ... is Pizza -> ... } para pintar los campos específicos de cada hija.",
        codigo: `LazyColumn(modifier = Modifier.weight(1f)) {
    items(listaMostrada) { pedido ->
        Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text("Pedido #\${pedido.numeroPedido} (\${pedido.prioridad})", fontWeight = FontWeight.Bold)
                pedido.productos.forEach { prod ->
                    when (prod) {
                        is Hamburguesa -> Text("\${prod.cantidad}x Hamburguesa (\${prod.carne}, queso=\${prod.llevaQueso})")
                        is Pizza -> Text("\${prod.cantidad}x Pizza \${prod.tipoPizza} (\${prod.tamanoPizza})")
                    }
                }
            } // Aquí termina la Column
        }
    }
}`
    },
    {
        titulo: "🧭 Guía Paso a Paso desde 0 (Qué pantalla hacer primero, Enums, Variables fijas, UIState, VM y UI)",
        tags: "guia paso a paso empezar ejercicio esquema pantallas primero variables fijas enums uistate viewmodel mainactivity checklist",
        pagina: "pagina12_guia_definitiva_paso_a_paso.html",
        nombrePagina: "12. Guía Definitiva Paso a Paso",
        explicacion: "Orden exacto de 8 fases: 0) Subrayar en 4 colores ➔ 1) Boceto de 4 pisos (o ViewModel común si hay 2 pantallas) ➔ 2) Carpetas + fotos + strings.xml ➔ 3) Variables fijas y Enums + Producto/Pedido ➔ 4) UIState ➔ 5) ViewModel ➔ 6) Pantalla piso por piso ➔ 7) MainActivity.",
        codigo: `// ORDEN DE CREACIÓN DEL PROYECTO (De dentro hacia fuera):
// 1. res/drawable + res/values/strings.xml (Fotos y textos fijos antes de programar)
// 2. datos/Enums.kt + datos/Producto.kt + datos/Pedido.kt (Moldes fijos)
// 3. datos/MiUIState.kt (1 val por cada campo que escribe/marca el usuario + listas)
// 4. ui/MiViewModel.kt (_uiState, actualizarX(), guardarPedido())
// 5. ui/MiPantalla.kt (Column -> Cabecera -> Formulario -> Guardar/Filtros -> LazyColumn)
// 6. MainActivity.kt (Scaffold -> MiPantalla(modifier = Modifier.padding(innerPadding)))`
    },
    {
        titulo: "🔒 Líneas FIJAS que son iguales (Tal Cual) en TODOS los ejercicios",
        tags: "lineas fijas tal cual siempre iguales imports viewmodel stateflow collectasstate scaffold emptyList composable",
        pagina: "pagina12_guia_definitiva_paso_a_paso.html#lineas-fijas",
        nombrePagina: "12. Guía Paso a Paso (#lineas-fijas)",
        explicacion: "Copia directa de las líneas que nunca cambian: MutableStateFlow + asStateFlow() en ViewModel, val state by vm.uiState.collectAsState() en la UI, Column(fillMaxSize), Text centrado con fillMaxWidth() y Scaffold con innerPadding.",
        codigo: `// 🔒 EN VIEWMODEL:
private val _uiState = MutableStateFlow(MiUIState())
val uiState: StateFlow<MiUIState> = _uiState.asStateFlow()

// 🔒 EN PANTALLA:
@Composable
fun MiPantalla(modifier: Modifier = Modifier, vm: MiViewModel = viewModel()) {
    val state by vm.uiState.collectAsState()
    Column(modifier = modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        // ...
    } // Aquí termina la Column
}

// 🔒 EN MAINACTIVITY:
Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
    MiPantalla(modifier = Modifier.padding(innerPadding))
}`
    },
    {
        titulo: "🌍 Multi-idioma completo en `strings.xml` + `values-en` + Enums con `@StringRes`",
        tags: "strings xml idioma traduccion multiidioma ingles espanol stringresource enum values-en %1$d",
        pagina: "pagina12_guia_definitiva_paso_a_paso.html#fase2",
        nombrePagina: "12. Guía Paso a Paso (Fase 2)",
        explicacion: "Mete TODOS los textos fijos en res/values/strings.xml (títulos, botones, labels, filtros y %1$d para números) y dale @StringRes a los Enums. Luego solo duplicas a res/values-en/strings.xml.",
        codigo: `// En res/values/strings.xml:
// <string name="carne_pollo">Pollo</string>
// <string name="pedido_n">Pedido #%1$d</string>

// En Kotlin (Enum con @StringRes):
enum class TipoCarne(@StringRes val textoRes: Int) {
    Pollo(R.string.carne_pollo),
    Ternera(R.string.carne_ternera)
}

// En la Pantalla (@Composable):
Text(text = stringResource(R.string.titulo_restaurante))
Text(text = stringResource(carne.textoRes))
Text(text = stringResource(R.string.pedido_n, pedido.numeroPedido))`
    },
    {
        titulo: "🎛️ Misma Elección de 3 Opciones de 5 Maneras (RadioButton, DropdownMenu, Botones, Acordeón, Checkbox)",
        tags: "3 opciones elegir radiobutton dropdownmenu botones acordeon checkbox exclusivo multiple set",
        pagina: "pagina11_combinaciones_pantallas_y_plantillas.html#elegir-3-opciones",
        nombrePagina: "11. Combinaciones (#elegir-3-opciones)",
        explicacion: "RadioButton, DropdownMenu, 3 Botones, Acordeón ▲/▼ y Checkbox exclusivo usan exactamente la misma variable en UIState (val tamano: TamanoPizza). Solo si el Checkbox es MÚLTIPLE (varias a la vez) cambias a Set<TamanoPizza>.",
        codigo: `// 1. RadioButton: TamanoPizza.entries.forEach { RadioButton(selected = state.tam == it, onClick = { vm.setTam(it) }) }
// 2. DropdownMenu: Box { Button(...); DropdownMenu(...) { TamanoPizza.entries.forEach { DropdownMenuItem(...) } } }
// 3. Checkbox múltiple (Set): val marcadas: Set<MiEnum> = emptySet() -> if (op in set) set - op else set + op`
    },
    {
        titulo: "🎨 Plantillas de Tipos de Botones, Colores, RadioButton, Checkbox, Switch y Cards",
        tags: "botones colores outlinedbutton textbutton iconbutton color red hex 0xff radiobutton checkbox switch colors borderstroke card outlinetextfield",
        pagina: "pagina11_combinaciones_pantallas_y_plantillas.html#plantillas-controles",
        nombrePagina: "11. Catálogo de Controles y Colores",
        explicacion: "Copia directa de todos los tipos de botones (Button, OutlinedButton, TextButton, IconButton, con colores), paleta Color.* y 0xFF..., RadioButtonDefaults.colors, CheckboxDefaults.colors, SwitchDefaults.colors y Card con BorderStroke.",
        codigo: `// Botón rojo/verde personalizado:
Button(onClick = { ... }, colors = ButtonDefaults.buttonColors(containerColor = Color.Red, contentColor = Color.White)) { Text("Borrar") }
// OutlinedButton con borde:
OutlinedButton(onClick = { ... }, border = BorderStroke(1.dp, Color.Blue)) { Text("Limpiar") }
// RadioButton con color:
RadioButton(selected = ok, onClick = { ... }, colors = RadioButtonDefaults.colors(selectedColor = Color.Red))
// Checkbox con color:
Checkbox(checked = ok, onCheckedChange = { ... }, colors = CheckboxDefaults.colors(checkedColor = Color(0xFF16A34A)))
// Colores pastel Card (0xFF obligatorio):
Card(colors = CardDefaults.cardColors(containerColor = if (urgente) Color(0xFFFFCDD2) else Color(0xFFC8E6C9))) { /* ... */ }`
    },
    {
        titulo: "🧭 Navegación entre Pantallas (Forma A: Enum + when | Forma B: NavHost + NavController)",
        tags: "navegacion pantallas dos pantallas navhost navcontroller popbackstack compartir viewmodel ruta",
        pagina: "pagina13_razonamiento_conceptos_clave.html#c14",
        nombrePagina: "13. Conceptos Clave (#c14)",
        explicacion: "Crea el ViewModel en el Composable padre y pásalo a ambas pantallas para compartir la lista. Puedes alternar pantallas rápido con enum + when o con NavHost.",
        codigo: `// Forma A (Rápida sin librerías): when (state.pantallaActual) { Pantalla.FORM -> ...; Pantalla.LISTA -> ... }
// Forma B (NavHost oficial):
val navController = rememberNavController()
NavHost(navController = navController, startDestination = "form") {
    composable("form") { PantallaForm(vm = vm, onSiguiente = { navController.navigate("lista") }) }
    composable("lista") { PantallaLista(vm = vm, onVolver = { navController.popBackStack() }) }
}`
    },
    {
        titulo: "↔️ LazyRow (Lista Horizontal Deslizable)",
        tags: "lazyrow horizontal carrusel tira deslizable botones categorias",
        pagina: "pagina13_razonamiento_conceptos_clave.html#c7",
        nombrePagina: "13. Conceptos Clave (#c7)",
        explicacion: "Igual que LazyColumn pero en horizontal para listas cortas o tiras de botones/tarjetas deslizables con el pulgar.",
        codigo: `LazyRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    items(categorias) { cat ->
        Button(onClick = { vm.seleccionar(cat) }) { Text(cat) }
    }
}`
    },
    {
        titulo: "📝 Prácticas Progresivas Guiadas (Dental, Biblioteca, Taller, Patinetes)",
        tags: "practicas guiadas ejercicios nivel basico medio reto solucion oculta pistas",
        pagina: "pagina14_practicas_guiadas.html",
        nombrePagina: "14. Prácticas Guiadas",
        explicacion: "4 prácticas completas de menor a mayor dificultad con análisis del enunciado, pistas desplegables, fases y solución oculta tras botón para corregirte tras intentarlo.",
        codigo: `// Entra en 14. Prácticas Guiadas para practicar:
// Nivel 1: Clínica Dental (1 lista + RadioButton + Checkbox)
// Nivel 2: Biblioteca (DropdownMenu + Check en Card + Filtro)
// Nivel 3: Taller Mecánico (Herencia + when + 2 Listas + Mover)
// Nivel 4: Patinetes (2 Pantallas + Set + LazyRow + Grid)`
    }
];

window.ejecutarBusquedaTotal = function(query, idContenedorResultados) {
    const cont = document.getElementById(idContenedorResultados);
    if (!cont) return;
    const q = (query || "").trim().toLowerCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "");

    if (!q) {
        cont.style.display = "none";
        cont.innerHTML = "";
        return;
    }

    const palabras = q.split(/\s+/).filter(Boolean);
    const resultados = window.BASE_BUSCADOR_TOTAL.map(item => {
        const textoCompleto = (item.titulo + " " + item.tags + " " + item.explicacion + " " + item.codigo)
            .toLowerCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "");
        let puntos = 0;
        palabras.forEach(pal => {
            if (item.titulo.toLowerCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "").includes(pal)) puntos += 5;
            if (item.tags.toLowerCase().normalize("NFD").replace(/[\u0300-\u036f]/g, "").includes(pal)) puntos += 3;
            if (textoCompleto.includes(pal)) puntos += 1;
        });
        return { item, puntos };
    }).filter(r => r.puntos > 0).sort((a, b) => b.puntos - a.puntos);

    cont.style.display = "block";
    if (resultados.length === 0) {
        cont.innerHTML = `<div style="padding:14px; background:#090d16; border:1px solid #475569; border-radius:10px; color:#fca5a5;">No he encontrado resultados exactos para "<b>${query}</b>". Prueba con palabras como: <code>cabecera</code>, <code>centrar</code>, <code>color</code>, <code>misma altura</code>, <code>listas</code>, <code>when</code>, <code>radiobutton</code>, <code>dropdown</code>, <code>grid</code>, <code>foco</code>, <code>borrar</code>, <code>herencia</code>.</div>`;
        return;
    }

    cont.innerHTML = resultados.slice(0, 6).map((r, idx) => {
        const it = r.item;
        const codeId = `searchCode_${idContenedorResultados}_${idx}`;
        const escapedCode = it.codigo.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");
        return `
            <div style="background:#090d16; border:1px solid #334155; border-left:5px solid #38bdf8; border-radius:10px; padding:14px; margin-bottom:12px; text-align:left;">
                <div style="display:flex; justify-content:space-between; align-items:center; flex-wrap:wrap; gap:8px; margin-bottom:6px;">
                    <strong style="color:#38bdf8; font-size:1rem;">${it.titulo}</strong>
                    <div style="display:flex; gap:8px;">
                        <a href="${it.pagina}" style="background:#1e293b; color:#93c5fd; border:1px solid #475569; padding:4px 10px; border-radius:6px; font-size:0.78rem; font-weight:700; text-decoration:none;">📖 Ver en ${it.nombrePagina} ➡️</a>
                        <button type="button" onclick="navigator.clipboard.writeText(document.getElementById('${codeId}').textContent); this.textContent='✅ ¡Copiado!'; setTimeout(()=>this.textContent='📋 Copiar Código', 1200);" style="background:#10b981; color:#052e16; border:none; padding:4px 10px; border-radius:6px; font-size:0.78rem; font-weight:900; cursor:pointer;">📋 Copiar Código</button>
                    </div>
                </div>
                <p style="color:#cbd5e1; font-size:0.86rem; margin-bottom:8px;">💡 ${it.explicacion}</p>
                <pre style="background:#050811; border:1px solid #1e293b; border-radius:8px; padding:10px; overflow-x:auto; margin:0;"><code id="${codeId}" style="font-family:Consolas,monospace; font-size:0.82rem; color:#e2e8f0;">${escapedCode}</code></pre>
            </div>
        `;
    }).join("");
};
