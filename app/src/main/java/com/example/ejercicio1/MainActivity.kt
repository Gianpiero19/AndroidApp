package com.example.ejercicio1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1.ui.theme.Ejercicio1Theme
import com.example.ejercicio1.ui.theme.Ejercicio1Theme

// Modelo de datos (con tipo)
data class Registro(
    val descripcion: String,
    val monto: Double,
    val fecha: String,
    val tipo: String // "Gasto" o "Cancelado"
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Ejercicio1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaRegistros()
                }
            }
        }
    }
}

@Composable
fun PantallaRegistros() {
    val registros = listOf(
        Registro("Gaseosa",5.00, "15-08-2025", "Gasto"),
        Registro("Almuerzo", 20.00, "15-08-2025", "Gasto"),
        Registro("Cena", 25.00, "15-08-2025", "Gasto"),
        Registro("Plin-Jhon", 60.00, "20-08-2025", "Cancelado"),
        Registro("Plin-Camila", 30.0, "25-08-2025", "Cancelado")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        registros.forEach { reg ->
            RegistroCard(registro = reg)
        }
    }
}

@Composable
fun RegistroCard(registro: Registro) {
    val colorMonto = if (registro.tipo == "Gasto") Color.Red else Color.Blue

    Card(
        modifier = Modifier
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Descripción (nombre)
            Text(
                text = registro.descripcion,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Fila: Fecha (izq) y Monto (der)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = registro.fecha,
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Text(
                    text = "S/ ${"%.2f".format(registro.monto)}",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorMonto
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PreviewPantalla() {
    Ejercicio1Theme {
        PantallaRegistros()
    }
}
