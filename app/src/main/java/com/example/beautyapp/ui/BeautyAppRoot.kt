package com.example.beautyapp.ui

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.beautyapp.viewModel.AuthViewModel
import com.example.beautyapp.ui.theme.BeautyAppTheme
import androidx.navigation.compose.*
import com.example.beautyapp.model.Venta

@Composable
fun BeautyAppRoot() {
    BeautyAppTheme(darkTheme = false) {
        val navController = rememberNavController()

        NavHost(navController = navController, startDestination = "login") {
            composable("login") {
                val authViewModel: AuthViewModel = viewModel()
                LoginScreen(
                    viewModel = authViewModel,
                    onLoginSuccess = { navController.navigate("pos") }
                )
            }

            composable("register") {
                RegisterScreen(
                    onRegisterSuccess = { navController.navigate("pos") }
                )
            }

            composable("pos") {
                BeautyAppPOS(
                    onShowHistorial = { navController.navigate("historial") },
                    onShowTicket = { venta ->
                        navController.navigate("ticket/${venta.folio}")
                    }
                )
            }

            composable("historial") {
                HistorialScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            composable("ticket/{folio}") { backStackEntry ->
                val folio = backStackEntry.arguments?.getString("folio")
                val venta = historialVentas.find { it.folio == folio }

                venta?.let {
                    TicketScreen(venta = it) {
                        navController.popBackStack()
                    }
                }
            }
        }
    }
}
