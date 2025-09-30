package com.example.beautyapp.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.beautyapp.model.Producto
import com.example.beautyapp.model.Venta
import java.text.SimpleDateFormat
import java.util.*



@Composable
fun BeautyAppPOS(
    onShowHistorial: () -> Unit,
    onShowTicket: (Venta) -> Unit
) {
    val context = LocalContext.current
    val productosDisponibles = remember {
        mutableStateListOf(
            Producto("Shampoo Reparador", 120.0, "https://firebasestorage.googleapis.com/v0/b/beautyapp-33032.firebasestorage.app/o/shampoo2.jpg?alt=media&token=0d1f710b-9d4a-4ebf-a180-b28a223b5fa4"),
            Producto("Plancha Profesional", 450.0, "https://firebasestorage.googleapis.com/v0/b/beautyapp-33032.firebasestorage.app/o/plancha.jpg?alt=media&token=473c9a2a-e40c-44cf-ad16-8488bf083117"),
            Producto("Pomada Blue", 299.0, "https://firebasestorage.googleapis.com/v0/b/beautyapp-33032.firebasestorage.app/o/pomadita.png?alt=media&token=08c66464-75cd-46bc-ba6a-27ba957c4db3"),
            Producto("Shampoo Cabello Rizado", 450.0, "https://firebasestorage.googleapis.com/v0/b/beautyapp-33032.firebasestorage.app/o/shampoo2.jpg?alt=media&token=0d1f710b-9d4a-4ebf-a180-b28a223b5fa4"),
            Producto("Mascarilla Momo", 299.0, "https://firebasestorage.googleapis.com/v0/b/beautyapp-33032.firebasestorage.app/o/mascarilla.jpg?alt=media&token=c6fb823f-c912-46d0-b17c-12f658316399")
        )
    }
    val carrito = remember { mutableStateListOf<Producto>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Productos del Salón", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onShowHistorial) {
                Text("Ver historial")
            }
        }

        LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
            items(productosDisponibles) { producto ->
                ProductoCard(producto = producto) {
                    carrito.add(producto)
                    Toast.makeText(context, "${producto.nombre} agregado al carrito", Toast.LENGTH_SHORT).show()
                }
            }
        }

        Divider()
        Text("Carrito de compra", style = MaterialTheme.typography.titleLarge)

        LazyColumn(modifier = Modifier.heightIn(max = 250.dp)) {
            items(carrito) { producto ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF3E8FF))
                ) {
                    Row(
                        modifier = Modifier
                            .padding(12.dp)
                            .fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(producto.nombre, fontSize = 16.sp, color = Color(0xFF4B0082))
                            Text("$${"%.2f".format(producto.precio)}", fontSize = 14.sp, color = Color(0xFF8B008B))
                        }
                        IconButton(onClick = { carrito.remove(producto) }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Eliminar",
                                tint = Color(0xFFB22222)
                            )
                        }
                    }
                }
            }
        }

        val total = carrito.sumOf { it.precio }

        Text("💰 Total: $${"%.2f".format(total)}", style = MaterialTheme.typography.titleMedium.copy(color = Color(0xFF8B008B)))

        Button(
            modifier = Modifier.align(Alignment.End),
            onClick = {
                val folio = "POS-${System.currentTimeMillis()}"
                val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
                val venta = Venta(folio, carrito.toList(), total, fecha)

                historialVentas.add(venta)
                carrito.clear()
                Toast.makeText(context, "Compra finalizada. Folio: $folio", Toast.LENGTH_LONG).show()
                onShowTicket(venta)
            },
            enabled = carrito.isNotEmpty(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB19CD9))
        ) {
            Text("Finalizar compra", color = Color.White)
        }
    }
}

