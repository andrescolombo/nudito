package com.example.nuditos.ui

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nuditos.R
import com.example.nuditos.data.Product
import com.example.nuditos.data.ProductCategory
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputLayout

/**
 * Diálogo para gestionar productos (añadir/quitar)
 */
class ProductManagerDialog : BottomSheetDialogFragment() {
    
    interface ProductManagerListener {
        fun onAddProduct(product: Product)
        fun onRemoveProduct(productId: String)
    }
    
    private var listener: ProductManagerListener? = null
    private var customProducts: List<Product> = emptyList()
    
    companion object {
        fun newInstance(
            listener: ProductManagerListener,
            customProducts: List<Product>
        ): ProductManagerDialog {
            return ProductManagerDialog().apply {
                this.listener = listener
                this.customProducts = customProducts
            }
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_product_manager, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupAddProduct(view)
        setupCustomProducts(view)
    }
    
    private fun setupAddProduct(view: View) {
        val productNameInput = view.findViewById<TextInputLayout>(R.id.productNameInput)
        val productEmojiInput = view.findViewById<TextInputLayout>(R.id.productEmojiInput)
        val addButton = view.findViewById<MaterialButton>(R.id.addProductButton)
        
        addButton.setOnClickListener {
            val name = productNameInput.editText?.text?.toString()?.trim()
            val emoji = productEmojiInput.editText?.text?.toString()?.trim()
            
            if (!name.isNullOrEmpty() && !emoji.isNullOrEmpty()) {
                val product = Product(
                    id = "custom_${System.currentTimeMillis()}",
                    name = name.uppercase(),
                    emoji = emoji,
                    category = ProductCategory.DRY_PANTRY, // Categoría por defecto
                    isSelected = false
                )
                
                listener?.onAddProduct(product)
                productNameInput.editText?.text?.clear()
                productEmojiInput.editText?.text?.clear()
                
                // Actualizar lista
                setupCustomProducts(view)
            }
        }
    }
    
    private fun setupCustomProducts(view: View) {
        val recyclerView = view.findViewById<RecyclerView>(R.id.customProductsRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = CustomProductsAdapter(customProducts) { productId ->
            listener?.onRemoveProduct(productId)
            setupCustomProducts(view) // Actualizar lista
        }
    }
}

/**
 * Adaptador para productos personalizados
 */
class CustomProductsAdapter(
    private val products: List<Product>,
    private val onRemoveClick: (String) -> Unit
) : RecyclerView.Adapter<CustomProductsAdapter.CustomProductViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CustomProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_custom_product, parent, false)
        return CustomProductViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: CustomProductViewHolder, position: Int) {
        holder.bind(products[position])
    }
    
    override fun getItemCount(): Int = products.size
    
    inner class CustomProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val productName = itemView.findViewById<TextView>(R.id.productName)
        private val removeButton = itemView.findViewById<MaterialButton>(R.id.removeButton)
        
        fun bind(product: Product) {
            productName.text = product.displayName
            
            removeButton.setOnClickListener {
                onRemoveClick(product.id)
            }
        }
    }
}
