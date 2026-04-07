package com.example.lab03_android_layouts

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab03_android_layouts.ui.theme.Lab03androidlayoutsTheme
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.Box
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.Image
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.ui.window.Dialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.rememberTooltipState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab03androidlayoutsTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TooltipDemo()
                }
            }
        }
    }
}

@Composable
fun LazyColumnDemo() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item { Text("Item 1", fontSize = 20.sp) }
        item { Text("Item 2", fontSize = 20.sp) }
        item { Text("Item 3", fontSize = 20.sp) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn() {
    Lab03androidlayoutsTheme { LazyColumnDemo() }
}

@Composable
fun LazyRowDemo() {
    LazyRow(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item { Text("Item 1", fontSize = 20.sp) }
        item { Text("Item 2", fontSize = 20.sp) }
        item { Text("Item 3", fontSize = 20.sp) }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyRow() {
    Lab03androidlayoutsTheme { LazyRowDemo() }
}

@Composable
fun GridDemo() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(9) { index ->
            Text("Item $index", fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewGrid() {
    Lab03androidlayoutsTheme { GridDemo() }
}

@Composable
fun ConstraintLayoutDemo() {
    ConstraintLayout(modifier = Modifier.fillMaxSize()) {
        val (titulo, subtitulo, boton) = createRefs()
        Text(
            text = "Título",
            fontSize = 24.sp,
            modifier = Modifier.constrainAs(titulo) {
                top.linkTo(parent.top, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )
        Text(
            text = "Subtítulo",
            fontSize = 16.sp,
            modifier = Modifier.constrainAs(subtitulo) {
                top.linkTo(titulo.bottom, margin = 8.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        )
        Button(
            onClick = { },
            modifier = Modifier.constrainAs(boton) {
                top.linkTo(subtitulo.bottom, margin = 16.dp)
                start.linkTo(parent.start)
                end.linkTo(parent.end)
            }
        ) {
            Text("Aceptar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewConstraintLayout() {
    Lab03androidlayoutsTheme { ConstraintLayoutDemo() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldDemo() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Mi App") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { }) {
                Text("+")
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Contenido principal", fontSize = 20.sp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun PreviewScaffold() {
    Lab03androidlayoutsTheme { ScaffoldDemo() }
}

@Composable
fun SurfaceDemo() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.primaryContainer
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Esto es un Surface", fontSize = 20.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSurface() {
    Lab03androidlayoutsTheme { SurfaceDemo() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AssistChip(
            onClick = { },
            label = { Text("Chip 1") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        AssistChip(
            onClick = { },
            label = { Text("Chip 2") }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun PreviewChip() {
    Lab03androidlayoutsTheme { ChipDemo() }
}

@Composable
fun BackdropScaffoldDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("BackdropScaffold", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            color = MaterialTheme.colorScheme.primaryContainer,
            modifier = Modifier.fillMaxWidth().height(150.dp)
        ) {
            Text("Capa trasera", modifier = Modifier.padding(16.dp), fontSize = 18.sp)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            color = MaterialTheme.colorScheme.surface,
            modifier = Modifier.fillMaxWidth().height(200.dp)
        ) {
            Text("Capa delantera", modifier = Modifier.padding(16.dp), fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBackdropScaffold() {
    Lab03androidlayoutsTheme { BackdropScaffoldDemo() }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowRowDemo() {
    FlowRow(
        modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(8) { index ->
            AssistChip(
                onClick = { },
                label = { Text("Item $index") }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun PreviewFlowRow() {
    Lab03androidlayoutsTheme { FlowRowDemo() }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowColumnDemo() {
    FlowColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(6) { index ->
            Text("Item $index", fontSize = 18.sp)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Preview(showBackground = true)
@Composable
fun PreviewFlowColumn() {
    Lab03androidlayoutsTheme { FlowColumnDemo() }
}

@Composable
fun AlertDialogDemo() {
    var mostrar by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { mostrar = true }) {
            Text("Mostrar Dialog")
        }
        if (mostrar) {
            AlertDialog(
                onDismissRequest = { mostrar = false },
                title = { Text("Alerta") },
                text = { Text("¿Deseas continuar?") },
                confirmButton = {
                    Button(onClick = { mostrar = false }) {
                        Text("Aceptar")
                    }
                },
                dismissButton = {
                    Button(onClick = { mostrar = false }) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() {
    Lab03androidlayoutsTheme { AlertDialogDemo() }
}

@Composable
fun CardDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Título de la tarjeta", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Contenido de la tarjeta con descripción.", fontSize = 16.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() {
    Lab03androidlayoutsTheme { CardDemo() }
}

@Composable
fun CheckboxDemo() {
    var checked by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = checked,
                onCheckedChange = { checked = it }
            )
            Text("Aceptar términos y condiciones", fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() {
    Lab03androidlayoutsTheme { CheckboxDemo() }
}

@Composable
fun FabDemo() {
    Box(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        FloatingActionButton(onClick = { }) {
            Text("+", fontSize = 24.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFab() {
    Lab03androidlayoutsTheme { FabDemo() }
}

@Composable
fun IconDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Favorito",
            tint = Color.Red,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Icon(
            imageVector = Icons.Default.Home,
            contentDescription = "Inicio",
            modifier = Modifier.size(64.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewIcon() {
    Lab03androidlayoutsTheme { IconDemo() }
}

@Composable
fun ImageDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            imageVector = Icons.Default.Favorite,
            contentDescription = "Imagen de ejemplo",
            modifier = Modifier.size(128.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Imagen de ejemplo", fontSize = 16.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewImage() {
    Lab03androidlayoutsTheme { ImageDemo() }
}

@Composable
fun ProgressBarDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator()
        Spacer(modifier = Modifier.height(16.dp))
        LinearProgressIndicator(progress = { 0.7f })
        Spacer(modifier = Modifier.height(8.dp))
        Text("Cargando...", fontSize = 16.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewProgressBar() {
    Lab03androidlayoutsTheme { ProgressBarDemo() }
}

@Composable
fun RadioButtonDemo() {
    var seleccionado by remember { mutableStateOf("Opción 1") }
    val opciones = listOf("Opción 1", "Opción 2", "Opción 3")
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        opciones.forEach { opcion ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = seleccionado == opcion,
                    onClick = { seleccionado = opcion }
                )
                Text(opcion, fontSize = 16.sp)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRadioButton() {
    Lab03androidlayoutsTheme { RadioButtonDemo() }
}

@Composable
fun SliderDemo() {
    var valor by remember { mutableStateOf(0.5f) }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Valor: ${(valor * 100).toInt()}%", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(16.dp))
        Slider(
            value = valor,
            onValueChange = { valor = it }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSlider() {
    Lab03androidlayoutsTheme { SliderDemo() }
}

@Composable
fun SpacerDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Elemento 1", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(32.dp))
        Text("Elemento 2", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(64.dp))
        Text("Elemento 3", fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSpacer() {
    Lab03androidlayoutsTheme { SpacerDemo() }
}

@Composable
fun SwitchDemo() {
    var activado by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Notificaciones: ", fontSize = 16.sp)
            Switch(
                checked = activado,
                onCheckedChange = { activado = it }
            )
        }
        Text(
            if (activado) "Activado" else "Desactivado",
            fontSize = 14.sp
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSwitch() {
    Lab03androidlayoutsTheme { SwitchDemo() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarDemo() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi Aplicación") },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favorito")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Contenido de la pantalla", fontSize = 18.sp)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun PreviewTopAppBar() {
    Lab03androidlayoutsTheme { TopAppBarDemo() }
}

@Composable
fun BottomNavigationDemo() {
    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Inicio") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
                    label = { Text("Favoritos") }
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Contenido principal", fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewBottomNavigation() {
    Lab03androidlayoutsTheme { BottomNavigationDemo() }
}

@Composable
fun DialogDemo() {
    var mostrar by remember { mutableStateOf(true) }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { mostrar = true }) {
            Text("Mostrar Dialog")
        }
        if (mostrar) {
            Dialog(onDismissRequest = { mostrar = false }) {
                Surface(
                    shape = MaterialTheme.shapes.medium,
                    tonalElevation = 8.dp
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Título del Dialog", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Este es un Dialog personalizado.", fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { mostrar = false }) {
                            Text("Cerrar")
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDialog() {
    Lab03androidlayoutsTheme { DialogDemo() }
}

@Composable
fun DividerDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Sección 1", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(thickness = 2.dp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Sección 2", fontSize = 18.sp)
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(thickness = 2.dp)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Sección 3", fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDivider() {
    Lab03androidlayoutsTheme { DividerDemo() }
}

@Composable
fun DropDownMenuDemo() {
    var expandido by remember { mutableStateOf(false) }
    var seleccionado by remember { mutableStateOf("Selecciona una opción") }
    val opciones = listOf("Opción 1", "Opción 2", "Opción 3")

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = { expandido = true }) {
            Text(seleccionado)
        }
        DropdownMenu(
            expanded = expandido,
            onDismissRequest = { expandido = false }
        ) {
            opciones.forEach { opcion ->
                DropdownMenuItem(
                    text = { Text(opcion) },
                    onClick = {
                        seleccionado = opcion
                        expandido = false
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDropDownMenu() {
    Lab03androidlayoutsTheme { DropDownMenuDemo() }
}

@Composable
fun LazyVerticalGridDemo() {
    LazyVerticalGrid(
        columns = GridCells.Adaptive(100.dp),
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(12) { index ->
            Card(
                modifier = Modifier.height(80.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text("Item $index", fontSize = 14.sp)
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyVerticalGrid() {
    Lab03androidlayoutsTheme { LazyVerticalGridDemo() }
}

@Composable
fun NavigationRailDemo() {
    Row(modifier = Modifier.fillMaxSize()) {
        NavigationRail {
            NavigationRailItem(
                selected = true,
                onClick = { },
                icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                label = { Text("Inicio") }
            )
            NavigationRailItem(
                selected = false,
                onClick = { },
                icon = { Icon(Icons.Default.Favorite, contentDescription = "Favoritos") },
                label = { Text("Favoritos") }
            )
        }
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Contenido principal", fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNavigationRail() {
    Lab03androidlayoutsTheme { NavigationRailDemo() }
}

@Composable
fun OutlinedTextFieldDemo() {
    var texto by remember { mutableStateOf("") }
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        OutlinedTextField(
            value = texto,
            onValueChange = { texto = it },
            label = { Text("Ingresa tu nombre") },
            placeholder = { Text("Nombre...") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text("Hola, $texto", fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlinedTextField() {
    Lab03androidlayoutsTheme { OutlinedTextFieldDemo() }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerDemo() {
    val pagerState = rememberPagerState(pageCount = { 3 })
    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { pagina ->
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Página ${pagina + 1}", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Preview(showBackground = true)
@Composable
fun PreviewPager() {
    Lab03androidlayoutsTheme { PagerDemo() }
}

@Composable
fun SnackbarDemo() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = {
                scope.launch {
                    snackbarHostState.showSnackbar("¡Mensaje de Snackbar!")
                }
            }) {
                Text("Mostrar Snackbar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSnackbar() {
    Lab03androidlayoutsTheme { SnackbarDemo() }
}

@Composable
fun TabRowDemo() {
    var tabSeleccionado by remember { mutableStateOf(0) }
    val tabs = listOf("Inicio", "Perfil", "Ajustes")
    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = tabSeleccionado) {
            tabs.forEachIndexed { index, titulo ->
                Tab(
                    selected = tabSeleccionado == index,
                    onClick = { tabSeleccionado = index },
                    text = { Text(titulo) }
                )
            }
        }
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Contenido de: ${tabs[tabSeleccionado]}", fontSize = 18.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTabRow() {
    Lab03androidlayoutsTheme { TabRowDemo() }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TooltipDemo() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TooltipBox(
            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
            tooltip = {
                PlainTooltip {
                    Text("Este es un tooltip")
                }
            },
            state = rememberTooltipState()
        ) {
            Button(onClick = { }) {
                Text("Mantén presionado")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun PreviewTooltip() {
    Lab03androidlayoutsTheme { TooltipDemo() }
}