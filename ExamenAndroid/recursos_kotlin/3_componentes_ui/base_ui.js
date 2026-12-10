// =========================================================================================
// CARPETA DE INFORMACIÓN 3: INTERFACES DE USUARIO COMPOSE (recursos_kotlin/3_componentes_ui/base_ui.js)
// Enfocada en formularios híbridos (datos escritos + datos elegidos) y mostrar diferentes listas
// =========================================================================================

window.GUIA_CONOCIMIENTO_UI = {
    generarCodigoUI: function(cfg) {
        const cap = (s) => s.charAt(0).toUpperCase() + s.slice(1);
        const hija1 = cap(cfg.subtipo1 || "Hamburguesa");
        const hija2 = cap(cfg.subtipo2 || "Pizza");
        const contenedor = cap(cfg.entidadLista || "Pedido");

        let codigo = `// =====================================================================\n`;
        codigo += `// PASO 1.4 - ARCHIVO: MainActivity.kt (o en ui/${contenedor}UI.kt)\n`;
        codigo += `// (Recuerda dejar tu primera línea "package ..." quieta arriba del todo)\n`;
        codigo += `// =====================================================================\n\n`;

        codigo += `import androidx.compose.foundation.clickable\n`;
        codigo += `import androidx.compose.foundation.layout.*\n`;
        codigo += `import androidx.compose.foundation.lazy.LazyColumn\n`;
        codigo += `import androidx.compose.foundation.lazy.items\n`;
        if (cfg.usaGrid) {
            codigo += `import androidx.compose.foundation.lazy.grid.GridCells\n`;
            codigo += `import androidx.compose.foundation.lazy.grid.LazyVerticalGrid\n`;
            codigo += `import androidx.compose.foundation.lazy.grid.items\n`;
        }
        codigo += `import androidx.compose.foundation.text.KeyboardOptions\n`;
        codigo += `import androidx.compose.material3.*\n`;
        codigo += `import androidx.compose.runtime.*\n`;
        codigo += `import androidx.compose.ui.Alignment\n`;
        codigo += `import androidx.compose.ui.Modifier\n`;
        codigo += `import androidx.compose.ui.graphics.Color\n`;
        codigo += `import androidx.compose.ui.text.font.FontWeight\n`;
        codigo += `import androidx.compose.ui.text.input.KeyboardType\n`;
        codigo += `import androidx.compose.ui.unit.dp\n`;
        codigo += `import androidx.lifecycle.viewmodel.compose.viewModel\n\n`;

        if (cfg.usaFecha) codigo += `@android.annotation.RequiresApi(android.os.Build.VERSION_CODES.O)\n`;
        codigo += `@Composable\n`;
        codigo += `fun Pantalla${contenedor}(\n`;
        codigo += `    modifier: Modifier = Modifier,\n`;
        codigo += `    vm: ${contenedor}ViewModel = viewModel()\n`;
        codigo += `) {\n`;
        codigo += `    // 1. Conectamos la pantalla a la pizarra del ViewModel\n`;
        codigo += `    val state by vm.uiState.collectAsState()\n\n`;

        if (cfg.usaDropdown) {
            codigo += `    // Variable local para abrir/cerrar el menú desplegable (DropdownMenu)\n`;
            codigo += `    var menuAbierto by remember { mutableStateOf(false) }\n\n`;
        }

        if (cfg.usaMultiplesListas !== false) {
            codigo += `    // 2. ELEGIMOS QUÉ LISTA MOSTRAR SEGÚN EL BOTÓN PULSADO\n`;
            codigo += `    // Como guardamos en diferentes listas (listaUrgentes y listaNormales),\n`;
            codigo += `    // para ver "TODOS" simplemente unimos las dos listas con el signo "+"!\n`;
            if (cfg.usaFiltro) {
                codigo += `    val listaVisible = when (state.filtroActual) {\n`;
                codigo += `        FiltroLista.TODOS -> state.listaUrgentes + state.listaNormales\n`;
                codigo += `        FiltroLista.URGENTES -> state.listaUrgentes\n`;
                codigo += `        FiltroLista.NORMALES -> state.listaNormales\n`;
                codigo += `    }\n\n`;
            } else {
                codigo += `    val listaVisible = state.listaUrgentes + state.listaNormales\n\n`;
            }
        } else {
            if (cfg.usaFiltro) {
                codigo += `    val listaVisible = when (state.filtroActual) {\n`;
                codigo += `        FiltroLista.TODOS -> state.listaElementos\n`;
                codigo += `        FiltroLista.URGENTES -> state.listaElementos.filter { it.urgente }\n`;
                codigo += `        FiltroLista.NORMALES -> state.listaElementos.filter { !it.urgente }\n`;
                codigo += `    }\n\n`;
            } else {
                codigo += `    val listaVisible = state.listaElementos\n\n`;
            }
        }

        codigo += `    Column(\n`;
        codigo += `        modifier = modifier.fillMaxSize().padding(14.dp),\n`;
        codigo += `        horizontalAlignment = Alignment.CenterHorizontally\n`;
        codigo += `    ) {\n`;
        codigo += `        Text(\n`;
        codigo += `            text = "Gestión de ${contenedor}s",\n`;
        codigo += `            style = MaterialTheme.typography.headlineMedium,\n`;
        codigo += `            color = MaterialTheme.colorScheme.primary\n`;
        codigo += `        )\n\n`;

        if (cfg.usaHerencia) {
            codigo += `        // --- PARTE A (DATO ESCRITO): Caja de texto para nombre/referencia ---\n`;
            codigo += `        OutlinedTextField(\n`;
            codigo += `            value = state.nombreEscrito,\n`;
            codigo += `            onValueChange = { vm.cambiarNombreEscrito(it) },\n`;
            codigo += `            label = { Text("Nombre del Cliente / Referencia (Escrito)") },\n`;
            codigo += `            singleLine = true,\n`;
            codigo += `            modifier = Modifier.fillMaxWidth()\n`;
            codigo += `        )\n\n`;

            codigo += `        // --- PARTE B (DATO ELEGIDO): Selector principal (${hija1} vs ${hija2}) ---\n`;
            if (cfg.usaDropdown) {
                codigo += `        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {\n`;
                codigo += `            Button(onClick = { menuAbierto = true }, modifier = Modifier.fillMaxWidth()) {\n`;
                codigo += `                Text("Tipo seleccionado: \${state.tipoElegido} ▾")\n`;
                codigo += `            }\n`;
                codigo += `            DropdownMenu(expanded = menuAbierto, onDismissRequest = { menuAbierto = false }) {\n`;
                codigo += `                listOf("${hija1}", "${hija2}").forEach { opcion ->\n`;
                codigo += `                    DropdownMenuItem(\n`;
                codigo += `                        text = { Text(opcion) },\n`;
                codigo += `                        onClick = { vm.cambiarTipo(opcion); menuAbierto = false }\n`;
                codigo += `                    )\n`;
                codigo += `                }\n`;
                codigo += `            }\n`;
                codigo += `        }\n\n`;
            } else {
                codigo += `        Row(verticalAlignment = Alignment.CenterVertically) {\n`;
                codigo += `            listOf("${hija1}", "${hija2}").forEach { opcion ->\n`;
                codigo += `                RadioButton(\n`;
                codigo += `                    selected = (state.tipoElegido == opcion),\n`;
                codigo += `                    onClick = { vm.cambiarTipo(opcion) }\n`;
                codigo += `                )\n`;
                codigo += `                Text(text = opcion, modifier = Modifier.padding(end = 12.dp))\n`;
                codigo += `            }\n`;
                codigo += `        } // Aquí termina la Row\n\n`;
            }

            codigo += `        // --- FORMULARIO CAMBIANTE CON "when" SEGÚN EL TIPO ELEGIDO ---\n`;
            codigo += `        when (state.tipoElegido) {\n`;
            codigo += `            "${hija1}" -> {\n`;
            codigo += `                Row(verticalAlignment = Alignment.CenterVertically) {\n`;
            codigo += `                    listOf("${cfg.op1Hija1 || 'Opción 1'}", "${cfg.op2Hija1 || 'Opción 2'}").forEach { op ->\n`;
            codigo += `                        RadioButton(selected = state.opcionHija1 == op, onClick = { vm.cambiarOpcionHija1(op) })\n`;
            codigo += `                        Text(op, modifier = Modifier.padding(end = 8.dp))\n`;
            codigo += `                    }\n`;
            codigo += `                    Checkbox(checked = state.extraHija1, onCheckedChange = { vm.cambiarExtraHija1(it) })\n`;
            codigo += `                    Text("${cfg.txtTrueHija1 || 'Extra'}")\n`;
            codigo += `                } // Aquí termina la Row\n`;
            codigo += `            }\n`;
            codigo += `            "${hija2}" -> {\n`;
            codigo += `                Row(verticalAlignment = Alignment.CenterVertically) {\n`;
            codigo += `                    listOf("Pequeña", "Mediana", "Grande").forEach { tam ->\n`;
            codigo += `                        RadioButton(selected = state.opcionHija2 == tam, onClick = { vm.cambiarOpcionHija2(tam) })\n`;
            codigo += `                        Text(tam, modifier = Modifier.padding(end = 8.dp))\n`;
            codigo += `                    }\n`;
            codigo += `                    Switch(checked = state.extraHija2, onCheckedChange = { vm.cambiarExtraHija2(it) })\n`;
            codigo += `                    Text(if (state.extraHija2) "${cfg.txtTrueHija2 || 'Especial'}" else "${cfg.txtFalseHija2 || 'Normal'}")\n`;
            codigo += `                } // Aquí termina la Row\n`;
            codigo += `            }\n`;
            codigo += `        }\n\n`;
        } else {
            codigo += `        // --- PARTE A (DATOS ESCRITOS): Cajas de texto ---\n`;
            codigo += `        OutlinedTextField(\n`;
            codigo += `            value = state.titulo,\n`;
            codigo += `            onValueChange = { vm.cambiarTitulo(it) },\n`;
            codigo += `            label = { Text("Título / Nombre") },\n`;
            codigo += `            isError = state.hayError,\n`;
            codigo += `            singleLine = true,\n`;
            codigo += `            modifier = Modifier.fillMaxWidth()\n`;
            codigo += `        )\n`;
            codigo += `        OutlinedTextField(\n`;
            codigo += `            value = state.descripcion,\n`;
            codigo += `            onValueChange = { vm.cambiarDescripcion(it) },\n`;
            codigo += `            label = { Text("Descripción / Detalle") },\n`;
            codigo += `            modifier = Modifier.fillMaxWidth().padding(top = 6.dp)\n`;
            codigo += `        )\n\n`;
            codigo += `        // --- PARTE B (DATO ELEGIDO): Categoría con RadioButtons ---\n`;
            codigo += `        Row(verticalAlignment = Alignment.CenterVertically) {\n`;
            codigo += `            listOf("${cfg.op1Hija1 || 'Opción 1'}", "${cfg.op2Hija1 || 'Opción 2'}").forEach { cat ->\n`;
            codigo += `                RadioButton(selected = state.categoriaElegida == cat, onClick = { vm.cambiarCategoria(cat) })\n`;
            codigo += `                Text(cat, modifier = Modifier.padding(end = 8.dp))\n`;
            codigo += `            }\n`;
            codigo += `        } // Aquí termina la Row\n\n`;
        }

        codigo += `        // --- FILA CANTIDAD (ESCRITO) + INTERRUPTOR DE URGENTE (ELEGIDO) + BOTÓN AÑADIR ---\n`;
        codigo += `        Row(\n`;
        codigo += `            modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),\n`;
        codigo += `            verticalAlignment = Alignment.CenterVertically,\n`;
        codigo += `            horizontalArrangement = Arrangement.spacedBy(8.dp)\n`;
        codigo += `        ) {\n`;
        codigo += `            OutlinedTextField(\n`;
        codigo += `                value = state.cantidadTexto,\n`;
        codigo += `                onValueChange = { vm.cambiarCantidad(it) },\n`;
        codigo += `                label = { Text("Cant.") },\n`;
        codigo += `                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),\n`;
        codigo += `                modifier = Modifier.weight(0.35f)\n`;
        codigo += `            )\n`;
        codigo += `            Row(verticalAlignment = Alignment.CenterVertically) {\n`;
        codigo += `                Text("Urgente")\n`;
        codigo += `                Switch(checked = state.esUrgente, onCheckedChange = { vm.cambiarUrgente(it) })\n`;
        codigo += `            } // Aquí termina la Row\n`;
        codigo += `            Button(onClick = { vm.insertar${contenedor}() }) {\n`;
        codigo += `                Text("Guardar")\n`;
        codigo += `            }\n`;
        codigo += `        } // Aquí termina la Row\n\n`;

        codigo += `        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))\n\n`;

        if (cfg.usaFiltro) {
            codigo += `        // --- BOTONES PARA CAMBIAR QUÉ LISTA SE VE (CON CONTADORES DE CADA LISTA) ---\n`;
            codigo += `        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {\n`;
            if (cfg.usaMultiplesListas !== false) {
                codigo += `            Button(onClick = { vm.cambiarFiltro(FiltroLista.TODOS) }, modifier = Modifier.weight(1f)) {\n`;
                codigo += `                Text("Todos (\${state.listaUrgentes.size + state.listaNormales.size})")\n`;
                codigo += `            }\n`;
                codigo += `            Button(onClick = { vm.cambiarFiltro(FiltroLista.URGENTES) }, modifier = Modifier.weight(1f)) {\n`;
                codigo += `                Text("Urgentes (\${state.listaUrgentes.size})")\n`;
                codigo += `            }\n`;
                codigo += `            Button(onClick = { vm.cambiarFiltro(FiltroLista.NORMALES) }, modifier = Modifier.weight(1f)) {\n`;
                codigo += `                Text("Normales (\${state.listaNormales.size})")\n`;
                codigo += `            }\n`;
            } else {
                codigo += `            Button(onClick = { vm.cambiarFiltro(FiltroLista.TODOS) }, modifier = Modifier.weight(1f)) { Text("Todos") }\n`;
                codigo += `            Button(onClick = { vm.cambiarFiltro(FiltroLista.URGENTES) }, modifier = Modifier.weight(1f)) { Text("Urgentes") }\n`;
                codigo += `            Button(onClick = { vm.cambiarFiltro(FiltroLista.NORMALES) }, modifier = Modifier.weight(1f)) { Text("Normales") }\n`;
            }
            codigo += `        } // Aquí termina la Row\n\n`;
        }

        if (cfg.usaGrid) {
            codigo += `        // --- CUADRÍCULA DE ELEMENTOS (LazyVerticalGrid) ---\n`;
            codigo += `        LazyVerticalGrid(\n`;
            codigo += `            columns = GridCells.Fixed(2),\n`;
            codigo += `            modifier = Modifier.fillMaxWidth().weight(1f).padding(top = 8.dp)\n`;
            codigo += `        ) {\n`;
            codigo += `            items(listaVisible) { elem ->\n`;
            codigo += `                ItemTarjeta${contenedor}(elem)\n`;
            codigo += `            }\n`;
            codigo += `        }\n`;
        } else {
            codigo += `        // --- LISTA DINÁMICA DE ELEMENTOS (LazyColumn con weight(1f)) ---\n`;
            codigo += `        LazyColumn(\n`;
            codigo += `            modifier = Modifier.fillMaxWidth().weight(1f).padding(top = 8.dp)\n`;
            codigo += `        ) {\n`;
            codigo += `            items(listaVisible) { elem ->\n`;
            codigo += `                ItemTarjeta${contenedor}(elem)\n`;
            codigo += `            }\n`;
            codigo += `        }\n`;
        }

        codigo += `    } // Aquí termina la Column principal\n`;
        codigo += `}\n\n`;

        codigo += `// --- DISEÑO DE CADA TARJETA DE LA LISTA ---\n`;
        codigo += `@Composable\n`;
        codigo += `fun ItemTarjeta${contenedor}(elem: ${contenedor}) {\n`;
        if (cfg.usaDesplegableCard) {
            codigo += `    var abierto by remember { mutableStateOf(false) }\n`;
        }
        codigo += `    Card(\n`;
        codigo += `        modifier = Modifier.fillMaxWidth().padding(4.dp)${cfg.usaDesplegableCard ? '.clickable { abierto = !abierto }' : ''},\n`;
        codigo += `        colors = CardDefaults.cardColors(\n`;
        codigo += `            containerColor = if (elem.urgente) Color(0xFFFFCDD2) else Color(0xFFC8E6C9)\n`;
        codigo += `        )\n`;
        codigo += `    ) {\n`;
        codigo += `        Column(modifier = Modifier.padding(12.dp)) {\n`;
        codigo += `            Row(verticalAlignment = Alignment.CenterVertically) {\n`;
        if (cfg.usaHerencia) {
            codigo += `                Text(\n`;
            codigo += `                    text = "\${elem.nombreEscrito} — \${elem.item.tipoNombre} (x\${elem.cantidad})",\n`;
            codigo += `                    fontWeight = FontWeight.Bold,\n`;
            codigo += `                    modifier = Modifier.weight(1f)\n`;
            codigo += `                )\n`;
        } else {
            codigo += `                Text(\n`;
            codigo += `                    text = "\${elem.titulo} (x\${elem.cantidad})",\n`;
            codigo += `                    fontWeight = FontWeight.Bold,\n`;
            codigo += `                    modifier = Modifier.weight(1f)\n`;
            codigo += `                )\n`;
        }
        codigo += `                Text(text = if (elem.urgente) "🔥 LISTA URGENTE" else "✅ LISTA NORMAL", fontWeight = FontWeight.Bold)\n`;
        codigo += `            } // Aquí termina la Row\n`;
        if (cfg.usaDesplegableCard) {
            codigo += `            if (abierto) {\n`;
            codigo += `                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))\n`;
            codigo += `                Text(text = "${cfg.usaHerencia ? '${elem.item}' : '${elem.descripcion} (${elem.categoria})'}")\n`;
            codigo += `            }\n`;
        } else {
            codigo += `            Text(text = "${cfg.usaHerencia ? '${elem.item}' : '${elem.descripcion} (${elem.categoria})'}")\n`;
        }
        if (cfg.usaFecha) codigo += `            Text(text = "Fecha: \${elem.fecha}")\n`;
        codigo += `        } // Aquí termina la Column\n`;
        codigo += `    }\n`;
        codigo += `}`;

        return codigo;
    }
};
