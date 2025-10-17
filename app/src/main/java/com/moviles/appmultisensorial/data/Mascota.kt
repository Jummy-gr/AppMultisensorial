package com.moviles.appmultisensorial.data

data class Mascota(
    val edadHumana: Int,
    val tamaño: String  // "Pequeño", "Mediano", "Grande"
) {
    fun calcularEdadCanina(): Int {
        return when (tamaño) {
            "Pequeño" -> edadHumana * 5
            "Mediano" -> edadHumana * 6
            "Grande" -> edadHumana * 7
            else -> 0
        }
    }
}