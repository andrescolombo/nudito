package com.example.nuditos.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * Maneja la persistencia de datos usando SharedPreferences
 */
class PreferencesManager(context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    
    companion object {
        private const val PREFS_NAME = "nuditos_preferences"
        private const val KEY_SELECTED_PRODUCTS = "selected_products"
        private const val KEY_FIRST_TIME = "first_time"
        private const val KEY_TOTAL_ITEMS_BOUGHT = "total_items_bought"
        private const val KEY_LAST_SHOPPING_DATE = "last_shopping_date"
        private const val KEY_SELECTED_STORE_TYPE = "selected_store_type"
    }
    
    /**
     * Guarda los IDs de productos seleccionados
     */
    fun saveSelectedProducts(productIds: Set<String>) {
        sharedPreferences.edit()
            .putStringSet(KEY_SELECTED_PRODUCTS, productIds)
            .apply()
    }
    
    /**
     * Obtiene los IDs de productos seleccionados
     */
    fun getSelectedProducts(): Set<String> {
        return sharedPreferences.getStringSet(KEY_SELECTED_PRODUCTS, emptySet()) ?: emptySet()
    }
    
    /**
     * Verifica si es la primera vez que se abre la app
     */
    fun isFirstTime(): Boolean {
        return sharedPreferences.getBoolean(KEY_FIRST_TIME, true)
    }
    
    /**
     * Marca que ya no es la primera vez
     */
    fun setNotFirstTime() {
        sharedPreferences.edit()
            .putBoolean(KEY_FIRST_TIME, false)
            .apply()
    }
    
    /**
     * Incrementa el contador de items comprados
     */
    fun incrementTotalItemsBought(count: Int) {
        val current = sharedPreferences.getInt(KEY_TOTAL_ITEMS_BOUGHT, 0)
        sharedPreferences.edit()
            .putInt(KEY_TOTAL_ITEMS_BOUGHT, current + count)
            .apply()
    }
    
    /**
     * Obtiene el total de items comprados
     */
    fun getTotalItemsBought(): Int {
        return sharedPreferences.getInt(KEY_TOTAL_ITEMS_BOUGHT, 0)
    }
    
    /**
     * Guarda la fecha de la última compra
     */
    fun saveLastShoppingDate(timestamp: Long) {
        sharedPreferences.edit()
            .putLong(KEY_LAST_SHOPPING_DATE, timestamp)
            .apply()
    }
    
    /**
     * Obtiene la fecha de la última compra
     */
    fun getLastShoppingDate(): Long {
        return sharedPreferences.getLong(KEY_LAST_SHOPPING_DATE, 0)
    }
    
    /**
     * Guarda el tipo de tienda seleccionado
     */
    fun saveSelectedStoreType(storeTypeName: String) {
        sharedPreferences.edit()
            .putString(KEY_SELECTED_STORE_TYPE, storeTypeName)
            .apply()
    }
    
    /**
     * Obtiene el tipo de tienda seleccionado
     */
    fun getSelectedStoreType(): String {
        return sharedPreferences.getString(KEY_SELECTED_STORE_TYPE, "SUPERMARKET") ?: "SUPERMARKET"
    }
    
    /**
     * Limpia todas las preferencias
     */
    fun clearAll() {
        sharedPreferences.edit().clear().apply()
    }
}
