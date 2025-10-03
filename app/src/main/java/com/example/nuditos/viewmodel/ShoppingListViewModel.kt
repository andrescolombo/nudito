package com.example.nuditos.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.nuditos.data.Product
import com.example.nuditos.data.ProductRepository
import com.example.nuditos.data.StoreType
import com.example.nuditos.utils.PreferencesManager

/**
 * ViewModel que maneja la lógica de la lista de compras
 */
class ShoppingListViewModel(application: Application) : AndroidViewModel(application) {
    
    private val preferencesManager = PreferencesManager(application)
    
    private val _leftColumnProducts = MutableLiveData<List<Product>>()
    val leftColumnProducts: LiveData<List<Product>> = _leftColumnProducts
    
    private val _rightColumnProducts = MutableLiveData<List<Product>>()
    val rightColumnProducts: LiveData<List<Product>> = _rightColumnProducts
    
    private val _selectedCount = MutableLiveData<Int>()
    val selectedCount: LiveData<Int> = _selectedCount
    
    private val _totalItemsBought = MutableLiveData<Int>()
    val totalItemsBought: LiveData<Int> = _totalItemsBought
    
    private val _totalPrice = MutableLiveData<Double>()
    val totalPrice: LiveData<Double> = _totalPrice
    
    private val _showWelcomeMessage = MutableLiveData<Boolean>()
    val showWelcomeMessage: LiveData<Boolean> = _showWelcomeMessage
    
    private val _currentStoreType = MutableLiveData<StoreType>()
    val currentStoreType: LiveData<StoreType> = _currentStoreType
    
    init {
        loadStoreType()
        loadProducts()
        loadStatistics()
        checkFirstTime()
    }
    
    private fun loadStoreType() {
        val storeTypeName = preferencesManager.getSelectedStoreType()
        val storeType = StoreType.values().find { it.name == storeTypeName } ?: StoreType.SUPERMARKET
        _currentStoreType.value = storeType
        ProductRepository.setStoreType(storeType)
    }
    
    private fun loadProducts() {
        val selectedIds = preferencesManager.getSelectedProducts()
        
        val (leftProducts, rightProducts) = ProductRepository.getBalancedProducts()
        
        val updatedLeftProducts = leftProducts.map { product ->
            product.copy(isSelected = selectedIds.contains(product.id))
        }
        
        val updatedRightProducts = rightProducts.map { product ->
            product.copy(isSelected = selectedIds.contains(product.id))
        }
        
        _leftColumnProducts.value = updatedLeftProducts
        _rightColumnProducts.value = updatedRightProducts
        
        updateSelectedCount()
    }
    
    private fun loadStatistics() {
        _totalItemsBought.value = preferencesManager.getTotalItemsBought()
    }
    
    private fun checkFirstTime() {
        _showWelcomeMessage.value = preferencesManager.isFirstTime()
        if (preferencesManager.isFirstTime()) {
            preferencesManager.setNotFirstTime()
        }
    }
    
    fun toggleProduct(productId: String, isSelected: Boolean) {
        updateProductSelection(productId, isSelected, _leftColumnProducts)
        updateProductSelection(productId, isSelected, _rightColumnProducts)
        saveSelectedProducts()
        updateSelectedCount()
    }
    
    private fun updateProductSelection(
        productId: String, 
        isSelected: Boolean, 
        productsLiveData: MutableLiveData<List<Product>>
    ) {
        val currentProducts = productsLiveData.value ?: return
        val updatedProducts = currentProducts.map { product ->
            if (product.id == productId) {
                product.copy(isSelected = isSelected)
            } else {
                product
            }
        }
        productsLiveData.value = updatedProducts
    }
    
    private fun saveSelectedProducts() {
        val allProducts = getAllProducts()
        val selectedIds = allProducts.filter { it.isSelected }.map { it.id }.toSet()
        preferencesManager.saveSelectedProducts(selectedIds)
    }
    
    private fun updateSelectedCount() {
        val count = getAllProducts().count { it.isSelected }
        _selectedCount.value = count
        
        // Calcular precio total de productos seleccionados
        val total = getAllProducts()
            .filter { it.isSelected }
            .sumOf { it.price }
        _totalPrice.value = total
    }
    
    fun clearAllSelections() {
        val leftProducts = _leftColumnProducts.value?.map { it.copy(isSelected = false) } ?: emptyList()
        val rightProducts = _rightColumnProducts.value?.map { it.copy(isSelected = false) } ?: emptyList()
        
        _leftColumnProducts.value = leftProducts
        _rightColumnProducts.value = rightProducts
        
        saveSelectedProducts()
        updateSelectedCount()
    }
    
    fun completeShoppingTrip() {
        val selectedCount = _selectedCount.value ?: 0
        if (selectedCount > 0) {
            preferencesManager.incrementTotalItemsBought(selectedCount)
            preferencesManager.saveLastShoppingDate(System.currentTimeMillis())
            _totalItemsBought.value = preferencesManager.getTotalItemsBought()
            clearAllSelections()
        }
    }
    
    fun getSelectedProducts(): List<Product> {
        return getAllProducts().filter { it.isSelected }
    }
    
    fun getFormattedTotalPrice(): String {
        val total = _totalPrice.value ?: 0.0
        return "%.2f €".format(total)
    }
    
    fun getSelectedProductsWithPrices(): List<Product> {
        return getAllProducts().filter { it.isSelected && it.price > 0.0 }
    }
    
    private fun getAllProducts(): List<Product> {
        val leftProducts = _leftColumnProducts.value ?: emptyList()
        val rightProducts = _rightColumnProducts.value ?: emptyList()
        return leftProducts + rightProducts
    }
    
    fun getShoppingStats(): Triple<Int, Int, Long> {
        return Triple(
            preferencesManager.getTotalItemsBought(),
            _selectedCount.value ?: 0,
            preferencesManager.getLastShoppingDate()
        )
    }
    
    fun changeStoreType(storeType: StoreType) {
        _currentStoreType.value = storeType
        ProductRepository.setStoreType(storeType)
        preferencesManager.saveSelectedStoreType(storeType.name)
        loadProducts() // Recargar productos del nuevo tipo de tienda
    }
    
    fun addCustomProduct(product: Product) {
        ProductRepository.addCustomProduct(product)
        preferencesManager.saveSelectedProducts(getSelectedProductIds())
        loadProducts() // Recargar lista con el nuevo producto
    }
    
    fun removeCustomProduct(productId: String) {
        ProductRepository.removeCustomProduct(productId)
        preferencesManager.saveSelectedProducts(getSelectedProductIds())
        loadProducts() // Recargar lista sin el producto eliminado
    }
    
    fun deleteProductFromList(product: Product) {
        // Esto eliminará productos tanto personalizados como predefinidos
        if (product.id.startsWith("custom_")) {
            // Es un producto personalizado - eliminar completamente
            ProductRepository.removeCustomProduct(product.id)
        } else {
            // Es un producto predefinido - bloquear (no mostrar más)
            ProductRepository.blockProduct(product.id)
        }
        
        preferencesManager.saveSelectedProducts(getSelectedProductIds())
        loadProducts() // Recargar lista actualizada
    }
    
    fun getCustomProducts(): List<Product> {
        return ProductRepository.getCustomProducts()
    }
    
    private fun getSelectedProductIds(): Set<String> {
        val allProducts = getAllProducts()
        return allProducts.filter { it.isSelected }.map { it.id }.toSet()
    }
}
