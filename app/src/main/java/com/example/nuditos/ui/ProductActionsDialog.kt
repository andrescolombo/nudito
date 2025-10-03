package com.example.nuditos.ui

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import com.example.nuditos.R
import com.example.nuditos.data.Product
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.google.android.material.button.MaterialButton

/**
 * Diálogo de acciones para productos (eliminar, mover, etc.)
 */
class ProductActionsDialog : BottomSheetDialogFragment() {
    
    interface ProductActionsListener {
        fun onDeleteProduct(product: Product)
        fun onMoveProduct(product: Product)
    }
    
    private var product: Product? = null
    private var listener: ProductActionsListener? = null
    
    companion object {
        fun newInstance(product: Product, listener: ProductActionsListener): ProductActionsDialog {
            return ProductActionsDialog().apply {
                this.product = product
                this.listener = listener
            }
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_product_actions, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val productName = view.findViewById<TextView>(R.id.productName)
        val deleteButton = view.findViewById<MaterialButton>(R.id.deleteButton)
        val moveButton = view.findViewById<MaterialButton>(R.id.moveButton)
        
        product?.let { product ->
            productName.text = "${product.emoji} ¿Qué hacer con ${product.displayName}?"
            
            // Botón Eliminar
            deleteButton.setOnClickListener {
                listener?.onDeleteProduct(product)
                Toast.makeText(requireContext(), "🗑️ ${product.displayName} eliminado", Toast.LENGTH_SHORT).show()
                dismiss()
            }
            
            // Botón Mover (futura funcionalidad)
            moveButton.setOnClickListener {
                listener?.onMoveProduct(product)
                Toast.makeText(requireContext(), "🔄 Función 'Mover' próximamente", Toast.LENGTH_SHORT).show()
                dismiss()
            }
        }
    }
}
