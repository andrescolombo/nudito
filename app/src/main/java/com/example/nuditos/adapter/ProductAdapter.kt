package com.example.nuditos.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.nuditos.R
import com.example.nuditos.data.Product
import com.google.android.material.switchmaterial.SwitchMaterial

/**
 * Adaptador para la lista de productos usando RecyclerView
 */
class ProductAdapter(
    private val onProductToggle: (Product, Boolean) -> Unit,
    private val onProductLongPress: (Product) -> Unit = { _ -> }
) : ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_items, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val productName: TextView = itemView.findViewById(R.id.productName)
        private val productPrice: TextView = itemView.findViewById(R.id.productPrice)
        private val productSwitch: SwitchMaterial = itemView.findViewById(R.id.productSwitch)

        fun bind(product: Product) {
            productName.text = product.displayName
            productPrice.text = product.formattedPrice
            
            // Remover listener temporalmente para evitar llamadas no deseadas
            productSwitch.setOnCheckedChangeListener(null)
            productSwitch.isChecked = product.isSelected
            
            // Configurar el listener del switch
            productSwitch.setOnCheckedChangeListener { _, isChecked ->
                onProductToggle(product, isChecked)
            }
            
            // Configurar Long Press en el item completo
            itemView.setOnLongClickListener {
                onProductLongPress(product)
                true // Consume el evento
            }
        }
    }

    private class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {
        override fun areItemsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Product, newItem: Product): Boolean {
            return oldItem == newItem
        }
    }
}
