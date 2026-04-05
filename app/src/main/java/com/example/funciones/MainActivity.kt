package com.example.funciones
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.os.Bundle
import android.view.Surface
import android.widget.Switch
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.funciones.ui.theme.FuncionesTheme
import androidx.compose.material3.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
private val GamerColors = darkColorScheme(
    primary = Color(0xFF00FFCC),
    onPrimary = Color(0xFF0F0C1B),
    primaryContainer = Color(0xFF3D0066),
    onPrimaryContainer = Color(0xFFFF00FF),
    secondary = Color(0xFF00BFFF),
    background = Color(0xFF0F0C1B),
    onBackground = Color(0xFFE0E0E0),
    surface = Color(0xFF1B1434),
    onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF2A1F4C)
)
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    // Envolvemos todo tu diseño en el tema Gamer que creamos
    MaterialTheme(
        colorScheme = GamerColors
    ) {
        Scaffold(
            topBar = { TopAppBar(title = { Text("🕹️ Player 1: Arcade") }) },
            floatingActionButton = { FABExample() }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item { ImagenExample() }
                item { LazyColumnExample() }
                item { LazyRowExample() }
                item { SurfaceExample() }
                item { RowExample() }
                item { ColumnExample() }
                item { CheckboxExample() }
                item { SwitchExample() }
                item { SliderExample() }
                item { ButtonExample() }
                item { CardExample() }
                item { ProgressBarExample() }
                item { DividerExample() }
                item { TextFieldExample() }
                item { SnackbarExample() }
                item { TabRowExample() }
            }
        }
    }
}
@Composable
fun ImagenExample() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            "Captura de tu Personaje Favorito",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Image(
            painter = painterResource(id = R.drawable.goku),
            contentDescription = "Imagen de ejemplo",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp))
        )
    }
}

@Composable
fun LazyColumnExample() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Historial de Partidas Recientes", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                .padding(8.dp)
        ) {
            repeat(3) {
                Text("Partida #$it - Victoria Magistral", modifier = Modifier.padding(vertical = 4.dp))
            }
        }
    }
}

@Composable
fun LazyRowExample() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Amigos Conectados", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))
                .padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            repeat(3) {
                Text("Gamer_$it 🟢", modifier = Modifier.padding(4.dp), color = MaterialTheme.colorScheme.onPrimaryContainer)
            }
        }
    }
}

@Composable
fun SurfaceExample() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.primaryContainer,
        shape = RoundedCornerShape(12.dp),
        shadowElevation = 4.dp
    ) {
        Text("Modo: Juegos de Rol (RPG)", modifier = Modifier.padding(16.dp), color = MaterialTheme.colorScheme.onPrimaryContainer)
    }
}

@Composable
fun RowExample() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Atacar ⚔️", fontWeight = FontWeight.Bold)
        Text("Defender 🛡️", color = MaterialTheme.colorScheme.secondary)
    }
}

@Composable
fun ColumnExample() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(12.dp)
    ) {
        Text("Misión Principal: Derrota al Jefe", style = MaterialTheme.typography.bodyLarge)
        Text("Misión Secundaria: Recolecta 5 pociones", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(checked = checked, onCheckedChange = { checked = it })
        Spacer(modifier = Modifier.width(8.dp))
        Text("Acepto las reglas de la comunidad gamer")
    }
}

@Composable
fun SwitchExample() {
    var state by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("Activar Chat de Voz")
        Switch(checked = state, onCheckedChange = { state = it })
    }
}

@Composable
fun SliderExample() {
    var value by remember { mutableStateOf(0.5f) }
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Sensibilidad del Control: ${(value * 100).toInt()}%", color = MaterialTheme.colorScheme.primary)
        Slider(value = value, onValueChange = { value = it })
    }
}

@Composable
fun ButtonExample() {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(8.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.secondary,
            contentColor = Color.White
        )
    ) {
        Text("INICIAR PARTIDA 🕹️", fontWeight = FontWeight.Bold)
    }
}

@Composable
fun CardExample() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Logro Desbloqueado", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Has completado el tutorial y estás listo para la aventura.", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

@Composable
fun ProgressBarExample() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("Progreso de Nivel (50%)", color = MaterialTheme.colorScheme.secondary)
        Spacer(modifier = Modifier.height(4.dp))
        LinearProgressIndicator(
            progress = { 0.5f },
            modifier = Modifier.fillMaxWidth(),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceVariant
        )
    }
}

@Composable
fun FABExample() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        FloatingActionButton(
            onClick = {},
            containerColor = MaterialTheme.colorScheme.primary
        ) {
            Text(
                text = "+",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
fun DividerExample() {
    HorizontalDivider(
        modifier = Modifier.padding(vertical = 8.dp),
        thickness = 2.dp,
        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
    )
}

@Composable
fun TextFieldExample() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Escribe tu Gamertag") },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true
    )
}

@Composable
fun SnackbarExample() {
    Snackbar(
        modifier = Modifier.padding(vertical = 4.dp),
        containerColor = MaterialTheme.colorScheme.surfaceVariant,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Text("¡Has subido de nivel! Felicitaciones")
    }
}

@Composable
fun TabRowExample() {
    var selectedTab by remember { mutableStateOf(0) }
    TabRow(
        selectedTabIndex = selectedTab,
        modifier = Modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }) {
            Text("Inventario", modifier = Modifier.padding(16.dp), color = if(selectedTab == 0) MaterialTheme.colorScheme.primary else Color.Gray)
        }
        Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }) {
            Text("Tienda", modifier = Modifier.padding(16.dp), color = if(selectedTab == 1) MaterialTheme.colorScheme.primary else Color.Gray)
        }
    }
}
