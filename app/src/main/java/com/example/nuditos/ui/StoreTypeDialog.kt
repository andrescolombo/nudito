package com.example.nuditos.ui

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.nuditos.R
import com.example.nuditos.data.StoreType
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

/**
 * Diálogo para seleccionar tipo de tienda
 */
class StoreTypeDialog : BottomSheetDialogFragment() {
    
    interface StoreTypeSelectedListener {
        fun onStoreTypeSelected(storeType: StoreType)
    }
    
    private var listener: StoreTypeSelectedListener? = null
    
    companion object {
        fun newInstance(listener: StoreTypeSelectedListener): StoreTypeDialog {
            return StoreTypeDialog().apply {
                this.listener = listener
            }
        }
    }
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_store_type, container, false)
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val recyclerView = view.findViewById<RecyclerView>(R.id.storeTypeRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        
        val adapter = StoreTypeAdapter { storeType ->
            listener?.onStoreTypeSelected(storeType)
            dismiss()
        }
        
        recyclerView.adapter = adapter
    }
}

/**
 * Adaptador para los tipos de tienda
 */
class StoreTypeAdapter(
    private val onStoreTypeClick: (StoreType) -> Unit
) : RecyclerView.Adapter<StoreTypeAdapter.StoreTypeViewHolder>() {
    
    private val storeTypes = StoreType.values().toList()
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoreTypeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_store_type, parent, false)
        return StoreTypeViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: StoreTypeViewHolder, position: Int) {
        holder.bind(storeTypes[position])
    }
    
    override fun getItemCount(): Int = storeTypes.size
    
    inner class StoreTypeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val iconText = itemView.findViewById<TextView>(R.id.storeIconText)
        private val nameText = itemView.findViewById<TextView>(R.id.storeNameText)
        private val descriptionText = itemView.findViewById<TextView>(R.id.storeDescriptionText)
        
        fun bind(storeType: StoreType) {
            iconText.text = storeType.emoji
            nameText.text = storeType.displayName
            
            // Descripción según el tipo
            descriptionText.text = when (storeType) {
                StoreType.SUPERMARKET -> "Alimentación y productos básicos"
                
StoreType.BUTCHER -> "Carnes frescas y embutidos"
                StoreType.HARDWARE -> "Herramientas y materiales"
                StoreType.PHARMACY -> "Medicamentos y cuidado personal"
                StoreType.GARDEN -> "Plantas y jardinería"
                StoreType.ELECTRONICS -> "Dispositivos electrónicos"
                StoreType.CLOTHING -> "Ropa y accesorios"
                StoreType.BOOKS -> "Libros y papelería"
                StoreType.OTHER -> "Otros productos"
            }
            
            itemView.setOnClickListener {
                onStoreTypeClick(storeType)
            }
        }
    }
}
