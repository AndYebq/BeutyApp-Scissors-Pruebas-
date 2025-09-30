package com.example.beautyapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.beautyapp.model.Producto
import com.example.beautyapp.model.Venta

data class Venta(
    val folio: String,
    val productos: List<Producto>,
    val total: Double,
    val fecha: String
)

val historialVentas = mutableStateListOf<Venta>() // acceso global

@Composable
fun HistorialScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Historial de Ventas",
            style = MaterialTheme.typography.headlineSmall.copy(
                fontSize = 22.sp,
                color = Color(0xFF6A5ACD) // Lavanda fuerte
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(historialVentas) { venta ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color(0xFFF3E8FF) // Lavanda claro
                    ),
                    shape = MaterialTheme.shapes.medium
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("🧾 Folio: ${venta.folio}", fontSize = 16.sp, color = Color(0xFF4B0082))
                        Text("📅 Fecha: ${venta.fecha}", fontSize = 14.sp, color = Color.Gray)
                        Spacer(modifier = Modifier.height(8.dp))
                        venta.productos.forEach {
                            Text("- ${it.nombre}: $${"%.2f".format(it.precio)}", fontSize = 14.sp)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("💰 Total: $${"%.2f".format(venta.total)}", fontSize = 15.sp, color = Color(0xFF8B008B))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.align(Alignment.End),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFB19CD9) // Botón lavanda
            )
        ) {
            Text("Volver", color = Color.White)
        }
    }
}


