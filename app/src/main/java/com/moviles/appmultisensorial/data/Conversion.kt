package com.moviles.appmultisensorial.data

data class Conversion(
    val monto: Double,
    val tipoConversion: String, // "USD_a_PEN" o "PEN_a_USD"
    val tasaCambio: Double = 3.80
) {
    fun convertir(): Double {
        return when (tipoConversion) {
            "USD_a_PEN" -> monto * tasaCambio
            "PEN_a_USD" -> monto / tasaCambio
            else -> 0.0
        }
    }

    fun obtenerSimboloOrigen(): String {
        return if (tipoConversion == "USD_a_PEN") "US$" else "S/."
    }

    fun obtenerSimboloDestino(): String {
        return if (tipoConversion == "USD_a_PEN") "S/." else "US$"
    }
}
