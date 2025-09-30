package com.example.beautyapp.viewModel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val auth = FirebaseAuth.getInstance()

    var isUserLoggedIn = mutableStateOf(auth.currentUser != null)
        private set

    fun login(email: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        auth.signInWithEmailAndPassword(email, password).addOnCompleteListener {
            if (it.isSuccessful) {
                isUserLoggedIn.value = true
                onSuccess()
            } else {
                onError(it.exception?.message ?: "Error desconocido")
            }
        }
    }

    fun register(email: String, password: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener {
            if (it.isSuccessful) {
                isUserLoggedIn.value = true
                onSuccess()
            } else {
                onError(it.exception?.message ?: "Error desconocido")
            }
        }
    }

    fun logout() {
        auth.signOut()
        isUserLoggedIn.value = false
    }
}
