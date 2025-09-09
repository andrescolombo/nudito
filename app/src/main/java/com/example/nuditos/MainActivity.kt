package com.example.nuditos

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.switchmaterial.SwitchMaterial

class MainActivity : AppCompatActivity() {

    private val leftColumnProducts = listOf(
        // 🥶 Congelados y fríos
        "🥛 CREMA", "🥚 HUEVOS", "🧀 QUESO", "🥪 FIAMBRES", "🧊 COMIDA CONGELADA",

        // 🍎 Frutas y panadería
        "🍎 FRUTA", "🍞 PANADERIA", "🍯 MERMELADAS", "🍪 GALLETAS",

        // ☕ Desayuno y básicos
        "🥣 CEREAL", "☕ CAFÉ", "🍫 CACAO", "🧈 MANTEQUILLA", "🧃 JUGOS",

        // 🌾 Despensa seca
        "🌾 HARINA",

        // 🛒 Otros
        "🍅 SALSAS", "🥓 FIAMBRES"
    )

    private val rightColumnProducts = listOf(
        // 🥩 Carnicería y frescos
        "🥩 CARNES", "🐔 AVES", "🥬 VERDURAS", "🥔 PATATAS", "🧅 CEBOLLAS",
        "🥛 LECHE", "🐟 PESCADO",

        // 🍚 Despensa seca
        "🍚 ARROZ", "🍜 FIDEOS", "🍝 ESPAGUETIS", "🍲 SOPAS",

        // 🌿 Condimentos
        "🫒 ACEITE", "🌶️ PIMIENTA", "🧂 SAL", "🌿 ESPECIAS", "🌭 MOSTAZA",
        "🍯 AZÚCAR", "🍵 TÉ", "🫒 VINAGRE",

        // 🧼 Higiene y limpieza
        "🧼 JABÓN", "🧴 SHAMPOO", "🧻 PAPEL HIGIÉNICO",
        "🧽 DETERGENTE PARA ROPA", "🫧 SUAVIZANTE"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val leftColumn = findViewById<LinearLayout>(R.id.leftColumn)
        val rightColumn = findViewById<LinearLayout>(R.id.rightColumn)
        val clearButton = findViewById<MaterialButton>(R.id.clearButton)

        setupProductList(leftColumn, leftColumnProducts)
        setupProductList(rightColumn, rightColumnProducts)

        clearButton.setOnClickListener {
            clearAllSelections(leftColumn)
            clearAllSelections(rightColumn)
            Toast.makeText(this, "✨ Selecciones limpiadas", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupProductList(column: LinearLayout, products: List<String>) {
        products.forEach { product ->
            val itemView = layoutInflater.inflate(R.layout.product_items, column, false)
            val productName = itemView.findViewById<TextView>(R.id.productName)
            val productSwitch = itemView.findViewById<SwitchMaterial>(R.id.productSwitch)

            productName.text = product

            productSwitch.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    Toast.makeText(this@MainActivity, "✅ $product agregado", Toast.LENGTH_SHORT).show()
                }
            }

            column.addView(itemView)
        }
    }

    private fun clearAllSelections(column: LinearLayout) {
        for (i in 0 until column.childCount) {
            val itemView = column.getChildAt(i)
            val productSwitch = itemView.findViewById<SwitchMaterial>(R.id.productSwitch)
            productSwitch.isChecked = false
        }
    }
}