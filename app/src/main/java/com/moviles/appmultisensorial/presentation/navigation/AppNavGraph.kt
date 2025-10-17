package com.moviles.appmultisensorial.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.moviles.appmultisensorial.presentation.calculadora.CalculadoraScreen
import com.moviles.appmultisensorial.presentation.catalogo.CatalogoScreen
import com.moviles.appmultisensorial.presentation.conversor.ConversorScreen
import com.moviles.appmultisensorial.presentation.main.MenuScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {
        composable("menu") {
            MenuScreen(navController = navController)
        }
        composable("calculadora") {
            CalculadoraScreen(navController = navController)
        }

        composable("conversor") {
            ConversorScreen(navController = navController)
        }

        composable("catalogo") {
            CatalogoScreen(navController = navController)
        }



    }
}