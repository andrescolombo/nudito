package com.example.nuditos.data

/**
 * Clase de datos que representa un producto en la lista de compras
 */
data class Product(
    val id: String,
    val name: String,
    val emoji: String,
    val category: ProductCategory,
    var isSelected: Boolean = false,
    var price: Double = 0.0,
    var currency: String = "€"
) {
    val displayName: String
        get() = "$emoji ${name.uppercase()}"
        
    val displayPrice: String
        get() = if (price > 0.0) "$price $currency" else "Sin precio"
        
    val formattedPrice: String
        get() = if (price > 0.0) "%.2f $currency".format(price) else "---"
}