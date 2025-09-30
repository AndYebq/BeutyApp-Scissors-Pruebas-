package com.example.beautyapp.model
import com.example.beautyapp.model.Producto

data class Venta(
    val folio: String,
    val productos: List<Producto>,
    val total: Double,
    val fecha: String
)
