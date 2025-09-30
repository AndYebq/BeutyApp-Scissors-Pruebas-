package com.example.beautyapp.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.beautyapp.model.Venta

@Composable
fun TicketScreen(venta: Venta, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("🧾 Ticket de Compra", style = MaterialTheme.typography.headlineSmall, color = Color(0xFF6A0DAD))
        Text("Folio: ${venta.folio}", fontSize = 16.sp)
        Text("Fecha: ${venta.fecha}", fontSize = 16.sp)

        Divider()

        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(venta.productos) { producto ->
                Text("- ${producto.nombre}: $${"%.2f".format(producto.precio)}", fontSize = 14.sp)
            }
        }

        Divider()

        Text("Total: $${"%.2f".format(venta.total)}", fontSize = 18.sp, color = Color(0xFF8B008B))

        Button(
            modifier = Modifier.align(Alignment.End),
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB19CD9))
        ) {
            Text("Volver", color = Color.White)
        }
    }
}
