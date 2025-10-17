package com.moviles.appmultisensorial.presentation.conversor

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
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
import com.moviles.appmultisensorial.data.Conversion

@Composable
fun ConversorScreen(navController: NavController) {
    var monto by remember { mutableStateOf("") }
    var tipoConversion by remember { mutableStateOf("USD_a_PEN") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Conversor de Divisas",
            style = androidx.compose.material3.MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Campo de monto
        OutlinedTextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto a convertir") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // RadioButtons para tipo de conversión
        Text("Tipo de conversión:")

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            RadioButton(
                selected = tipoConversion == "USD_a_PEN",
                onClick = { tipoConversion = "USD_a_PEN" }
            )
            Text("USD a PEN")

            Spacer(modifier = Modifier.weight(1f))

            RadioButton(
                selected = tipoConversion == "PEN_a_USD",
                onClick = { tipoConversion = "PEN_a_USD" }
            )
            Text("PEN a USD")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Botón convertir
        Button(
            onClick = {
                val montoNumero = monto.toDoubleOrNull()
                if (montoNumero != null && montoNumero > 0) {
                    val conversion = Conversion(montoNumero, tipoConversion)
                    val resultadoConversion = conversion.convertir()
                    val simboloOrigen = conversion.obtenerSimboloOrigen()
                    val simboloDestino = conversion.obtenerSimboloDestino()

                    resultado = "$simboloOrigen${montoNumero} = $simboloDestino${"%.2f".format(resultadoConversion)}"
                } else {
                    resultado = "❌ Ingresa un monto válido"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Convertir")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mostrar resultado en una Card
        if (resultado.isNotEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = resultado,
                    style = androidx.compose.material3.MaterialTheme.typography.headlineSmall,
                    modifier = Modifier.padding(16.dp)
                )
            }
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