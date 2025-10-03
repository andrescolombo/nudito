package com.example.nuditos

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nuditos.adapter.ProductAdapter
import com.example.nuditos.data.Product
import com.example.nuditos.data.StoreType
import com.example.nuditos.ui.ProductActionsDialog
import com.example.nuditos.ui.ProductManagerDialog
import com.example.nuditos.ui.StoreTypeDialog
import com.example.nuditos.utils.AnimationUtils
import com.example.nuditos.utils.NotificationHelper
import com.example.nuditos.viewmodel.ShoppingListViewModel
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private val viewModel: ShoppingListViewModel by viewModels()
    private lateinit var notificationHelper: NotificationHelper
    
    private lateinit var leftAdapter: ProductAdapter
    private lateinit var rightAdapter: ProductAdapter
    
    private lateinit var leftRecyclerView: RecyclerView
    private lateinit var rightRecyclerView: RecyclerView
    private lateinit var clearButton: MaterialButton
    private lateinit var completeButton: MaterialButton
    private lateinit var manageProductsButton: MaterialButton
    private lateinit var selectStoreButton: MaterialButton
    private lateinit var storeTypeText: TextView
    private lateinit var shareFab: FloatingActionButton
    private lateinit var welcomeCard: MaterialCardView
    private lateinit var selectedCountText: TextView
    private lateinit var totalPriceText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        notificationHelper = NotificationHelper(this)
        
        initializeViews()
        setupRecyclerViews()
        setupObservers()
        setupClickListeners()
        
        // Animar la entrada de elementos
        animateInitialViews()
    }

    private fun initializeViews() {
        leftRecyclerView = findViewById(R.id.leftRecyclerView)
        rightRecyclerView = findViewById(R.id.rightRecyclerView)
        clearButton = findViewById(R.id.clearButton)
        completeButton = findViewById(R.id.completeButton)
        manageProductsButton = findViewById(R.id.manageProductsButton)
        selectStoreButton = findViewById(R.id.selectStoreButton)
        storeTypeText = findViewById(R.id.storeTypeText)
        shareFab = findViewById(R.id.shareFab)
        welcomeCard = findViewById(R.id.welcomeCard)
        selectedCountText = findViewById(R.id.selectedCountText)
        totalPriceText = findViewById(R.id.totalPriceText)
    }

    private fun setupRecyclerViews() {
        // Configurar adaptadores
        leftAdapter = ProductAdapter(
            onProductToggle = { product, isSelected ->
                onProductToggle(product, isSelected)
            },
            onProductLongPress = { product ->
                onProductLongPress(product)
            }
        )
        
        rightAdapter = ProductAdapter(
            onProductToggle = { product, isSelected ->
                onProductToggle(product, isSelected)
            },
            onProductLongPress = { product ->
                onProductLongPress(product)
            }
        )

        // Configurar RecyclerViews
        leftRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = leftAdapter
            isNestedScrollingEnabled = false
        }

        rightRecyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = rightAdapter
            isNestedScrollingEnabled = false
        }
    }

    private fun setupObservers() {
        // Observar productos de la columna izquierda
        viewModel.leftColumnProducts.observe(this) { products ->
            leftAdapter.submitList(products)
        }

        // Observar productos de la columna derecha
        viewModel.rightColumnProducts.observe(this) { products ->
            rightAdapter.submitList(products)
        }

        // Observar contador de productos seleccionados
        viewModel.selectedCount.observe(this) { count ->
            selectedCountText.text = "📝 $count seleccionados"
            completeButton.isEnabled = count > 0
            
            // Cambiar texto del botón según el estado
            completeButton.text = if (count > 0) {
                "✅ Completar compra ($count)"
            } else {
                "✅ Completar compra"
            }
        }

        // Observar precio total de productos seleccionados
        viewModel.totalPrice.observe(this) { total ->
            totalPriceText.text = "💰 ${viewModel.getFormattedTotalPrice()} total"
        }

        // Observar mensaje de bienvenida
        viewModel.showWelcomeMessage.observe(this) { showWelcome ->
            if (showWelcome) {
                welcomeCard.visibility = View.VISIBLE
                AnimationUtils.slideUp(welcomeCard)
            } else {
                welcomeCard.visibility = View.GONE
            }
        }

        // Observar tipo de tienda actual
        viewModel.currentStoreType.observe(this) { storeType ->
            storeTypeText.text = "${storeType.emoji} ${storeType.displayName}"
        }
    }

    private fun setupClickListeners() {
        clearButton.setOnClickListener {
            AnimationUtils.pulse(clearButton)
            if (viewModel.selectedCount.value ?: 0 > 0) {
                viewModel.clearAllSelections()
                showSnackbar("🗑️ Lista limpiada")
            } else {
                showSnackbar("ℹ️ No hay productos seleccionados")
            }
        }

        completeButton.setOnClickListener {
            AnimationUtils.pulse(completeButton)
            val selectedCount = viewModel.selectedCount.value ?: 0
            if (selectedCount > 0) {
                viewModel.completeShoppingTrip()
                showSnackbar("🎉 ¡Compra completada! $selectedCount productos comprados")
                
                // Mostrar animación de celebración
                celebrateCompletion()
            }
        }

        shareFab.setOnClickListener {
            AnimationUtils.pulse(shareFab)
            shareShoppingList()
        }

        // Botón para cambiar tipo de tienda
        selectStoreButton.setOnClickListener {
            AnimationUtils.pulse(selectStoreButton)
            showStoreTypeDialog()
        }

        // Botón para gestionar productos
        manageProductsButton.setOnClickListener {
            AnimationUtils.pulse(manageProductsButton)
            showProductManagerDialog()
        }

        // Ocultar mensaje de bienvenida al tocarlo
        welcomeCard.setOnClickListener {
            AnimationUtils.slideDown(welcomeCard) {
                welcomeCard.visibility = View.GONE
            }
        }
    }

    private fun onProductToggle(product: Product, isSelected: Boolean) {
        viewModel.toggleProduct(product.id, isSelected)

        val message = if (isSelected) {
            "✅ ${product.displayName} agregado"
        } else {
            "❌ ${product.displayName} removido"
        }

        // Mostrar notificación en la parte superior usando Snackbar
        showTopSnackbar(message)
    }

    private fun shareShoppingList() {
        val selectedProducts = viewModel.getSelectedProducts()

        if (selectedProducts.isEmpty()) {
            showSnackbar("ℹ️ Selecciona productos para compartir")
            return
        }

        val totalPrice = viewModel.getFormattedTotalPrice()
        val productsWithPrices = selectedProducts.filter { it.price > 0.0 }

        val shoppingList = buildString {
            appendLine("🛒 Mi Lista de Compras - Nuditos")
            appendLine("═══════════════════════════════")
            appendLine()

            selectedProducts.groupBy { it.category }.forEach { (category, products) ->
                appendLine("${category.emoji} ${category.displayName}:")
                products.forEach { product ->
                    val priceInfo = if (product.price > 0.0) {
                        "  (${product.formattedPrice})"
                    } else ""
                    appendLine("  • ${product.displayName}$priceInfo")
                }
                appendLine()
            }

            appendLine("📊 Resumen:")
            appendLine("  • ${selectedProducts.size} productos seleccionados")
            if (productsWithPrices.isNotEmpty()) {
                appendLine("  • ${productsWithPrices.size} productos con precio")
                appendLine("  • Total estimado: $totalPrice")
            }
            appendLine()
            appendLine("📱 Generado con Nuditos")
        }

        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, shoppingList)
            putExtra(Intent.EXTRA_SUBJECT, "Mi Lista de Compras")
        }

        startActivity(Intent.createChooser(shareIntent, "Compartir lista de compras"))
    }

    private fun showSnackbar(message: String) {
        Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_SHORT)
            .setAnchorView(shareFab)
            .show()
    }

    private fun showTopSnackbar(message: String) {
        // Toast personalizado para la parte superior
        val toast = Toast.makeText(this, message, Toast.LENGTH_SHORT)
        toast.setGravity(android.view.Gravity.TOP or android.view.Gravity.CENTER_HORIZONTAL, 0, 160)
        toast.show()
    }
    
    private fun animateInitialViews() {
        // Animar la entrada del FAB
        Handler(Looper.getMainLooper()).postDelayed({
            AnimationUtils.scaleIn(shareFab, 400)
        }, 500)
    }
    
    private fun celebrateCompletion() {
        // Animar el FAB como celebración
        Handler(Looper.getMainLooper()).postDelayed({
            AnimationUtils.pulse(shareFab, 1.3f, 200)
        }, 100)
        
        Handler(Looper.getMainLooper()).postDelayed({
            AnimationUtils.pulse(shareFab, 1.2f, 150)
        }, 300)
    }
    
    private fun showStoreTypeDialog() {
        val dialog = StoreTypeDialog.newInstance(object : StoreTypeDialog.StoreTypeSelectedListener {
            override fun onStoreTypeSelected(storeType: StoreType) {
                viewModel.changeStoreType(storeType)
                showSnackbar("🏪 Tienda cambiada: ${storeType.displayName}")
            }
        })
        dialog.show(supportFragmentManager, "StoreTypeDialog")
    }

    private fun onProductLongPress(product: Product) {
        showProductActionsDialog(product)
    }

    private fun showProductActionsDialog(product: Product) {
        val dialog = ProductActionsDialog.newInstance(
            product,
            object : ProductActionsDialog.ProductActionsListener {
                override fun onDeleteProduct(product: Product) {
                    viewModel.deleteProductFromList(product)
                    showSnackbar("🗑️ ${product.displayName} eliminado")
                }

                override fun onMoveProduct(product: Product) {
                    // Función futura
                    showSnackbar("🔄 Función 'Mover' en desarrollo")
                }
            }
        )
        dialog.show(supportFragmentManager, "ProductActionsDialog")
    }

    private fun showProductManagerDialog() {
        val customProducts = viewModel.getCustomProducts()
        val dialog = ProductManagerDialog.newInstance(
            object : ProductManagerDialog.ProductManagerListener {
                override fun onAddProduct(product: Product) {
                    viewModel.addCustomProduct(product)
                    showSnackbar("➕ Producto añadido: ${product.displayName}")
                }

                override fun onRemoveProduct(productId: String) {
                    viewModel.removeCustomProduct(productId)
                    showSnackbar("🗑️ Producto eliminado")
                }
            },
            customProducts
        )
        dialog.show(supportFragmentManager, "ProductManagerDialog")
    }

    override fun onPause() {
        super.onPause()
        
        // Mostrar notificación si hay productos seleccionados
        val selectedCount = viewModel.selectedCount.value ?: 0
        if (selectedCount > 0) {
            notificationHelper.showShoppingReminder(selectedCount)
        }
    }
}