package com.moviles.appmultisensorial.presentation.catalogo

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.rememberAsyncImagePainter
import com.moviles.appmultisensorial.data.Producto

// Productos con imágenes SEGURAS y que NO FALLAN
val productosTecnologicos = listOf(
    Producto(
        nombre = "iPhone 15 Pro",
        precio = 4500.00,
        categoria = "Smartphone",
        imagenUrl = "https://images.unsplash.com/photo-1592750475338-74b7b21085ab?w=400" // iPhone
    ),
    Producto(
        nombre = "MacBook Air M2",
        precio = 5200.00,
        categoria = "Laptop",
        imagenUrl = "https://images.unsplash.com/photo-1541807084-5c52b6b3adef?w=400" // Laptop
    ),
    Producto(
        nombre = "Samsung Galaxy S24",
        precio = 3800.00,
        categoria = "Smartphone",
        imagenUrl = "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400" // Samsung
    ),
    Producto(
        nombre = "AirPods Pro",
        precio = 899.00,
        categoria = "Accesorio",
        imagenUrl = "https://images.unsplash.com/photo-1600294037681-c80b4cb5b434?w=400" // Audífonos
    ),
    Producto(
        nombre = "iPad Pro",
        precio = 3200.00,
        categoria = "Tablet",
        imagenUrl = "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400" // Tablet
    ),
    Producto(
        nombre = "Apple Watch",
        precio = 1500.00,
        categoria = "Wearable",
        imagenUrl = "https://images.unsplash.com/photo-1579586337278-3f436c8e6d45?w=400" // Reloj
    )
)
@Composable
fun CatalogoScreen(navController: NavController) {
    val totalPrecios = productosTecnologicos.sumOf { it.precio }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Título
        Text(
            text = "Catálogo de Productos Tecnológicos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Lista de productos
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(productosTecnologicos) { producto ->
                ProductoCard(producto = producto)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

// Botón flotante para regresar
        Button(
            onClick = { navController.navigate("menu") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        ) {
            Text("← Volver al Menú Principal")
        }

        // Total acumulado
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Total acumulado: S/. ${"%.2f".format(totalPrecios)}",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ✅ BOTÓN PARA REGRESAR AL MENÚ - AGREGADO
        Button(
            onClick = {
                navController.navigate("menu")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al Menú Principal")
        }
    }
}
@Composable
fun ProductoCard(producto: Producto) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagen con manejo de errores
            Image(
                painter = rememberAsyncImagePainter(
                    model = producto.imagenUrl,
                    error = androidx.compose.ui.res.painterResource(android.R.drawable.ic_menu_report_image)
                ),
                contentDescription = "Imagen de ${producto.nombre}",
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.size(16.dp))

            // Información del producto
            Column {
                Text(
                    text = producto.nombre,
                    style = MaterialTheme.typography.titleMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Precio: S/. ${"%.2f".format(producto.precio)}",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = "Categoría: ${producto.categoria}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}