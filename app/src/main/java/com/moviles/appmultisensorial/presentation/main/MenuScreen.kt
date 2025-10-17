package com.moviles.appmultisensorial.presentation.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun MenuScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Menú Principal - Examen DAM")

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = { navController.navigate("calculadora") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calculadora de Edad Canina")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("conversor") },  // ← Cambia esto
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Conversor de Divisas")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { navController.navigate("catalogo") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Catálogo de Productos")
        }
    }
}