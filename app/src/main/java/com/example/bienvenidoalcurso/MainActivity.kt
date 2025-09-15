package com.example.bienvenidoalcurso

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bienvenidoalcurso.ui.theme.BienvenidoAlCursoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BienvenidoAlCursoTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Aquí eliges qué ejemplo quieres ver
                    ExampleLazyColumn()
                }
            }
        }
    }
}

//////////////////////////
// CONTENEDORES
//////////////////////////

@Composable
fun ExampleLazyColumn() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(5) { index ->
            Text("Elemento $index", fontSize = 20.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyColumn() {
    ExampleLazyColumn()
}

@Composable
fun ExampleLazyRow() {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(16.dp)
    ) {
        items(5) { index ->
            Text("Item $index", fontSize = 20.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewLazyRow() {
    ExampleLazyRow()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleScaffold() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Ejemplo Scaffold") })
        }
    ) { padding ->
        Text("Contenido principal", modifier = Modifier.padding(padding))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScaffold() {
    ExampleScaffold()
}

@Composable
fun ExampleSurface() {
    Surface(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth(),
        color = MaterialTheme.colorScheme.primary
    ) {
        Text(
            "Surface con color primario",
            modifier = Modifier.padding(16.dp),
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSurface() {
    ExampleSurface()
}

//////////////////////////
// CONTROLES
//////////////////////////

@Composable
fun ExampleCard() {
    Card(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Título de la tarjeta", fontWeight = FontWeight.Bold)
            Text("Este es un contenido dentro de una Card.")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCard() {
    ExampleCard()
}

@Composable
fun ExampleCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it }
        )
        Text("¿Aceptar?", modifier = Modifier.padding(start = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewCheckbox() {
    ExampleCheckbox()
}

@Composable
fun ExampleFloatingActionButton() {
    FloatingActionButton(onClick = { /* Acción */ }) {
        Icon(Icons.Filled.Favorite, contentDescription = "FAB")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFAB() {
    ExampleFloatingActionButton()
}

@Composable
fun ExampleProgressBar() {
    CircularProgressIndicator()
}

@Preview(showBackground = true)
@Composable
fun PreviewProgressBar() {
    ExampleProgressBar()
}

@Composable
fun ExampleRadioButton() {
    var selected by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        RadioButton(
            selected = selected,
            onClick = { selected = !selected }
        )
        Text("Opción seleccionada", modifier = Modifier.padding(start = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewRadioButton() {
    ExampleRadioButton()
}

@Composable
fun ExampleSlider() {
    var sliderValue by remember { mutableStateOf(0.5f) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Valor: $sliderValue")
        Slider(value = sliderValue, onValueChange = { sliderValue = it })
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSlider() {
    ExampleSlider()
}

@Composable
fun ExampleSwitch() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Switch(checked = checked, onCheckedChange = { checked = it })
        Text("Activar opción", modifier = Modifier.padding(start = 8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewSwitch() {
    ExampleSwitch()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExampleTopAppBar() {
    TopAppBar(
        title = { Text("TopAppBar Ejemplo") }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewTopAppBar() {
    ExampleTopAppBar()
}

@Composable
fun ExampleAlertDialog() {
    var openDialog by remember { mutableStateOf(true) }
    if (openDialog) {
        AlertDialog(
            onDismissRequest = { openDialog = false },
            title = { Text("Título del diálogo") },
            text = { Text("Mensaje del AlertDialog.") },
            confirmButton = {
                Button(onClick = { openDialog = false }) { Text("OK") }
            },
            dismissButton = {
                Button(onClick = { openDialog = false }) { Text("Cancelar") }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewAlertDialog() {
    ExampleAlertDialog()
}

@Composable
fun ExampleOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Ingrese texto") }
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewOutlinedTextField() {
    ExampleOutlinedTextField()
}
