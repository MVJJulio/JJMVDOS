package com.example.jjmvdos.Navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.jjmvdos.pantallas.Clientes
import com.example.jjmvdos.pantallas.Inicio
import com.example.jjmvdos.pantallas.LightSensor


@Composable
fun Nav(){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Inicio"
    ) {
        composable("Inicio") {
            Inicio(navController)
        }
        composable("Listado") {
            Clientes(navController)
        }
        composable("UserSensor") {
            LightSensor(navController)
        }
    }
}
