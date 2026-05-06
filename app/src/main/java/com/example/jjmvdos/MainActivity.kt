package com.example.jjmvdos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.jjmvdos.Navegacion.Nav
import com.example.jjmvdos.ui.theme.JJMVDOSTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JJMVDOSTheme {
                Nav()
            }
        }
    }
}
