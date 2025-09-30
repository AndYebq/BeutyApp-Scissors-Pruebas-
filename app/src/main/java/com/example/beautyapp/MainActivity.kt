package com.example.beautyapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.firebase.FirebaseApp
import com.example.beautyapp.ui.BeautyAppRoot
import com.example.beautyapp.ui.theme.BeautyAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContent {
            setContent {
                BeautyAppRoot()
            }

        }
        }

    }
