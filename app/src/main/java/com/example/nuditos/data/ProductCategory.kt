package com.example.nuditos.data

/**
 * Enum que define las categorías de productos
 */
enum class ProductCategory(val displayName: String, val emoji: String) {
    // Supermercado
    FROZEN_COLD("Congelados y fríos", "🥶"),
    FRUITS_BAKERY("Frutas y panadería", "🍎"),
    BREAKFAST_BASICS("Desayuno y básicos", "☕"),
    DRY_PANTRY("Despensa seca", "🌾"),
    SAUCES_OTHERS("Salsas y otros", "🍅"),
    MEAT_FRESH("Carnicería y frescos", "🥩"),
    CONDIMENTS("Condimentos", "🌿"),
    HYGIENE_CLEANING("Higiene y limpieza", "🧼"),
    
    // Carnicería
    MEAT_SPECIALIZED("Carnes especializadas", "🥩"),
    CHARcuterie("Embutidos", "🥓"),
    
    // Ferretería
    TOOLS("Herramientas", "🔨"),
    ELECTRICAL("Elementos eléctricos", "⚡"),
    PLUMBING("Fontanería", "🔧"),
    PAINT("Pintura y acabados", "🎨"),
    
    // Farmacia
    MEDICINES("Medicamentos", "💊"),
    PERSONAL_CARE("Cuidado personal", "🧴"),
    
    // Jardinería
    GARDEN_SUPPLIES("Suministros jardín", "🌱"),
    PLANTS("Plantas", "🌿");
    
    companion object {
        fun getById(id: String): ProductCategory {
            return values().find { it.name == id } ?: FROZEN_COLD
        }
    }
}

/**
 * Enum que define los tipos de tienda
 */
enum class StoreType(val displayName: String, val emoji: String, val customizable: Boolean = true) {
    SUPERMARKET("Supermercado", "🛒", true),
    BUTCHER("Carnicería", "🥩", true),
    HARDWARE("Ferretería", "🔨", true),
    PHARMACY("Farmacia", "💊", true),
    GARDEN("Jardinería", "🌱", true),
    ELECTRONICS("Electrónica", "📱", true),
    CLOTHING("Ropa", "👕", true),
    BOOKS("Librería", "📚", true),
    OTHER("Otro", "🏪", true)
}

/**
 * Clase de datos para productos personalizados
 */
data class CustomProduct(
    val id: String,
    val name: String,
    val emoji: String,
    val category: ProductCategory,
    val storeType: StoreType,
    var isSelected: Boolean = false,
    val isCustom: Boolean = true
) {
    val displayName: String
        get() = "$emoji ${name.uppercase()}"
        
    fun toProduct(): Product {
        return Product(id, name, emoji, category, isSelected)
    }
}