package com.moviles.appmultisensorial.presentation.calculadora

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.moviles.appmultisensorial.data.Mascota

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculadoraScreen(navController: NavController) {
    var edad by remember { mutableStateOf("") }
    var tamaño by remember { mutableStateOf("Pequeño") }
    var expanded by remember { mutableStateOf(false) }
    var resultado by remember { mutableStateOf("") }

    val tamaños = listOf("Pequeño", "Mediano", "Grande")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Calculadora de Edad Canina",
            style = androidx.compose.material3.MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Campo de edad
        OutlinedTextField(
            value = edad,
            onValueChange = { edad = it },
            label = { Text("Edad del perro (años humanos)") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Dropdown para tamaño
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = tamaño,
                onValueChange = {},
                readOnly = true,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                label = { Text("Tamaño del perro") }
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                tamaños.forEach { item ->
                    DropdownMenuItem(
                        text = { Text(item) },
                        onClick = {
                            tamaño = item
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón calcular
        Button(
            onClick = {
                val edadNumero = edad.toIntOrNull()
                if (edadNumero != null && edadNumero > 0) {
                    val mascota = Mascota(edadNumero, tamaño)
                    val edadCanina = mascota.calcularEdadCanina()
                    resultado = "¡Tu perro tiene $edadCanina años perrunos! 🐕"
                } else {
                    resultado = "❌ Ingresa una edad válida (número positivo)"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular Edad Canina")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar resultado
        if (resultado.isNotEmpty()) {
            Text(
                text = resultado,
                style = androidx.compose.material3.MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Botón volver al menú
        Button(
            onClick = { navController.navigate("menu") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al Menú Principal")
        }
    }
}