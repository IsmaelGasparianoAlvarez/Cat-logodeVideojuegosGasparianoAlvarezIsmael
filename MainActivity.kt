package com.example.catalogodevideojuegosgasparianoalvarezismael
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaDeJuegos()
                }
            }
        }
    }
}

data class Juego(
    val nombre: String,
    val consola: String,
    val dibujito: ImageVector
)

@Composable
fun PantallaDeJuegos() {
    val misJuegos = listOf(
        Juego("Mario Kart 8", "Nintendo Switch", Icons.Filled.PlayArrow),
        Juego("Grand Theft Auto V", "PlayStation 5", Icons.Filled.Star),
        Juego("Resident Evil: Requiem", "Xbox Series X", Icons.Filled.Warning),
        Juego("Halo Infinite", "Xbox Series X", Icons.Filled.Info),
        Juego("The Last of Us Part I", "PlayStation 5", Icons.Filled.Person),
        Juego("Counter-Strike 2", "PC", Icons.Filled.Lock),
        Juego("EA Sports FC 26", "PlayStation 5", Icons.Filled.Face),
        Juego("Cyberpunk 2077", "PC", Icons.Filled.Settings),
        Juego("Call of Duty: Warzone", "PlayStation 5", Icons.Filled.Send),
        Juego("Battlefield 2042", "PC", Icons.Filled.Build)
    )

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Mi Catálogo de Juegos",
            fontSize = 28.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(16.dp)
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(misJuegos) { jueguito ->
                CuadritoDeJuego(jueguito)
            }
        }
    }
}

@Composable
fun CuadritoDeJuego(juegoActual: Juego) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = juegoActual.dibujito,
                    contentDescription = "icono del juego",
                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = juegoActual.nombre,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = juegoActual.consola,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}