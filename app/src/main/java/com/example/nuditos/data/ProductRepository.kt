package com.example.nuditos.data

/**
 * Repositorio que maneja los datos de los productos
 */
object ProductRepository {
    
    private var selectedStoreType: StoreType = StoreType.SUPERMARKET
    private val customProducts = mutableMapOf<StoreType, MutableList<Product>>()
    private val blockedProducts = mutableSetOf<String>() // Productos eliminados/bloqueados
    
    init {
        // Inicializar listas vacías para productos personalizados
        StoreType.values().forEach { storeType ->
            customProducts[storeType] = mutableListOf()
        }
    }
    
    fun setStoreType(storeType: StoreType) {
        selectedStoreType = storeType
    }
    
    fun getCurrentStoreType(): StoreType = selectedStoreType
    
    fun getBalancedProducts(): Pair<List<Product>, List<Product>> {
        val allProducts = getAllProductsForCurrentStore()
        
        // Equilibrar productos en dos columnas
        val leftProducts = mutableListOf<Product>()
        val rightProducts = mutableListOf<Product>()
        
        // Alternar productos entre columnas para mejor distribución
        allProducts.forEachIndexed { index, product ->
            if (index % 2 == 0) {
                leftProducts.add(product)
            } else {
                rightProducts.add(product)
            }
        }
        
        return Pair(leftProducts, rightProducts)
    }
    
    private fun getAllProductsForCurrentStore(): List<Product> {
        val baseProducts = when (selectedStoreType) {
            StoreType.SUPERMARKET -> getSupermarketProducts() + customProducts[StoreType.SUPERMARKET]!!
            StoreType.BUTCHER -> getButcherProducts() + customProducts[StoreType.BUTCHER]!!
            StoreType.HARDWARE -> getHardwareProducts() + customProducts[StoreType.HARDWARE]!!
            StoreType.PHARMACY -> getPharmacyProducts() + customProducts[StoreType.PHARMACY]!!
            StoreType.GARDEN -> getGardenProducts() + customProducts[StoreType.GARDEN]!!
            else -> customProducts[selectedStoreType]!!
        }
        
        return filterBlockedProducts(baseProducts)
    }
    
    private fun getSupermarketProducts(): List<Product> = listOf(
        // Congelados y fríos
        Product("crema", "crema", "🥛", ProductCategory.MEAT_FRESH, false, 1.20),
        Product("huevos", "huevos", "🥚", ProductCategory.MEAT_FRESH, false, 2.50),
        Product("queso", "queso", "🧀", ProductCategory.MEAT_FRESH, false, 3.80),
        Product("fiambres1", "fiambres", "🥪", ProductCategory.MEAT_FRESH, false, 4.20),
        Product("comida_congelada", "comida congelada", "🧊", ProductCategory.FROZEN_COLD, false, 5.90),
        Product("helados", "helados", "🍦", ProductCategory.FROZEN_COLD, false, 3.50),
        
        // Frutas y panadería
        Product("fruta", "fruta", "🍎", ProductCategory.FRUITS_BAKERY, false, 2.80),
        Product("panaderia", "panadería", "🍞", ProductCategory.FRUITS_BAKERY, false, 0.95),
        Product("mermeladas", "mermeladas", "🍯", ProductCategory.FRUITS_BAKERY, false, 3.20),
        Product("galletas", "galletas", "🍪", ProductCategory.FRUITS_BAKERY, false, 2.10),
        Product("pan_tostado", "pan tostado", "🍞", ProductCategory.FRUITS_BAKERY, false, 1.40),
        
        // Desayuno y básicos
        Product("cereal", "cereal", "🥣", ProductCategory.BREAKFAST_BASICS, false, 4.50),
        Product("cafe", "café", "☕", ProductCategory.BREAKFAST_BASICS, false, 5.80),
        Product("cacao", "cacao", "🍫", ProductCategory.BREAKFAST_BASICS, false, 3.90),
        Product("mantequilla", "mantequilla", "🧈", ProductCategory.BREAKFAST_BASICS, false, 2.60),
        Product("jugos", "jugos", "🧃", ProductCategory.BREAKFAST_BASICS, false, 2.20),
        
        // Carnicería y frescos
        Product("carnes", "carnes", "🥩", ProductCategory.MEAT_FRESH, false, 8.50),
        Product("aves", "aves", "🐔", ProductCategory.MEAT_FRESH, false, 4.80),
        Product("verduras", "verduras", "🥬", ProductCategory.MEAT_FRESH, false, 3.20),
        Product("patatas", "patatas", "🥔", ProductCategory.MEAT_FRESH, false, 1.80),
        Product("cebollas", "cebollas", "🧅", ProductCategory.MEAT_FRESH, false, 1.60),
        Product("leche", "leche", "🥛", ProductCategory.MEAT_FRESH, false, 0.85),
        Product("pescado", "pescado", "🐟", ProductCategory.MEAT_FRESH, false, 7.90),
        
        // Despensa seca
        Product("harina", "harina", "🌾", ProductCategory.DRY_PANTRY, false, 2.00),
        Product("arroz", "arroz", "🍚", ProductCategory.DRY_PANTRY, false, 2.30),
        Product("fideos", "fideos", "🍜", ProductCategory.DRY_PANTRY, false, 1.50),
        Product("espaguetis", "espaguetis", "🍝", ProductCategory.DRY_PANTRY, false, 1.40),
        Product("sopas", "sopas", "🍲", ProductCategory.DRY_PANTRY, false, 3.80),
        Product("lentejas", "lentejas", "🫘", ProductCategory.DRY_PANTRY, false, 2.90),
        
        // Condimentos
        Product("aceite", "aceite", "🫒", ProductCategory.CONDIMENTS, false, 4.20),
        Product("pimienta", "pimienta", "🌶️", ProductCategory.CONDIMENTS, false, 3.50),
        Product("sal", "sal", "🧂", ProductCategory.CONDIMENTS, false, 0.70),
        Product("especias", "especias", "🌿", ProductCategory.CONDIMENTS, false, 4.50),
        Product("mostaza", "mostaza", "🌭", ProductCategory.CONDIMENTS, false, 2.80),
        Product("azucar", "azúcar", "🍯", ProductCategory.CONDIMENTS, false, 1.40),
        Product("te", "té", "🍵", ProductCategory.CONDIMENTS, false, 3.90),
        
        // Higiene y limpieza
        Product("jabon", "jabón", "🧼", ProductCategory.HYGIENE_CLEANING, false, 1.80),
        Product("shampoo", "shampoo", "🧴", ProductCategory.HYGIENE_CLEANING, false, 4.50),
        Product("papel_higienico", "papel higiénico", "🧻", ProductCategory.HYGIENE_CLEANING, false, 6.90),
        Product("detergente", "detergente para ropa", "🧽", ProductCategory.HYGIENE_CLEANING, false, 5.20),
        Product("suavizante", "suavizante", "🫧", ProductCategory.HYGIENE_CLEANING, false, 3.60),
        
        // Salsas y otros
        Product("salsas", "salsas", "🍅", ProductCategory.SAUCES_OTHERS, false, 2.90),
        Product("vinagre", "vinagre", "🫒", ProductCategory.SAUCES_OTHERS, false, 1.50),
        Product("ketchup", "ketchup", "🍅", ProductCategory.SAUCES_OTHERS, false, 2.20),
        Product("mayonesa", "mayonesa", "🫒", ProductCategory.SAUCES_OTHERS, false, 2.60)
    )
    
    private fun getButcherProducts(): List<Product> = listOf(
        Product("res", "carne de res", "🥩", ProductCategory.MEAT_FRESH),
        Product("cerdo", "carne de cerdo", "🐷", ProductCategory.MEAT_FRESH),
        Product("pollo", "pollo", "🐔", ProductCategory.MEAT_FRESH),
        Product("pavo", "pavo", "🦃", ProductCategory.MEAT_FRESH),
        Product("cordero", "cordero", "🐑", ProductCategory.MEAT_FRESH),
        Product("chorizo", "chorizo", "🥓", ProductCategory.MEAT_FRESH),
        Product("jamon", "jamón", "🍖", ProductCategory.MEAT_FRESH),
        Product("salchichas", "salchichas", "🌭", ProductCategory.MEAT_FRESH),
        Product("salchichon", "salchichón", "🥓", ProductCategory.MEAT_FRESH),
        Product("pechuga", "pechuga", "🍗", ProductCategory.MEAT_FRESH),
        Product("muslos", "muslos", "🍗", ProductCategory.MEAT_FRESH),
        Product("alitas", "alitas", "🍗", ProductCategory.MEAT_FRESH)
    )
    
    private fun getHardwareProducts(): List<Product> = listOf(
        Product("clavos", "clavos", "🔨", ProductCategory.TOOLS),
        Product("martillo", "martillo", "🔨", ProductCategory.TOOLS),
        Product("destornillador", "destornillador", "🔧", ProductCategory.TOOLS),
        Product("taladro", "taladro", "⚡", ProductCategory.ELECTRICAL),
        Product("enchufe", "enchufe", "🔌", ProductCategory.ELECTRICAL),
        Product("tuberia", "tubería", "🔧", ProductCategory.PLUMBING),
        Product("pintura", "pintura", "🎨", ProductCategory.PAINT),
        Product("brocha", "brocha", "🖌️", ProductCategory.PAINT),
        Product("cemento", "cemento", "🧱", ProductCategory.PLUMBING),
        Product("arena", "arena", "⛏️", ProductCategory.PLUMBING)
    )
    
    private fun getPharmacyProducts(): List<Product> = listOf(
        Product("vitaminas", "vitaminas", "💊", ProductCategory.HYGIENE_CLEANING),
        Product("analgesico", "analgésico", "💊", ProductCategory.HYGIENE_CLEANING),
        Product("termometro", "termómetro", "🌡️", ProductCategory.HYGIENE_CLEANING),
        Product("curitas", "curitas", "🩹", ProductCategory.HYGIENE_CLEANING),
        Product("gasa", "gasa", "🩺", ProductCategory.HYGIENE_CLEANING),
        Product("algodon", "algodón", "🗑️", ProductCategory.HYGIENE_CLEANING),
        Product("alcohol", "alcohol", "🧴", ProductCategory.HYGIENE_CLEANING),
        Product("crema_hidratante", "crema hidratante", "🧴", ProductCategory.HYGIENE_CLEANING)
    )
    
    private fun getGardenProducts(): List<Product> = listOf(
        Product("flores", "flores", "🌸", ProductCategory.PLANTS),
        Product("arbustos", "arbustos", "🌳", ProductCategory.PLANTS),
        Product("semillas", "semillas", "🌱", ProductCategory.GARDEN_SUPPLIES),
        Product("tierra", "tierra", "🌍", ProductCategory.GARDEN_SUPPLIES),
        Product("fertilizante", "fertilizante", "🌿", ProductCategory.GARDEN_SUPPLIES),
        Product("maceta", "maceta", "🪴", ProductCategory.GARDEN_SUPPLIES),
        Product("regadera", "regadera", "💧", ProductCategory.GARDEN_SUPPLIES),
        Product("pala", "pala", "🔨", ProductCategory.GARDEN_SUPPLIES)
    )
    
    fun addCustomProduct(product: Product) {
        customProducts[selectedStoreType]?.add(product)
    }
    
    fun removeCustomProduct(productId: String) {
        customProducts[selectedStoreType]?.removeAll { it.id == productId }
    }
    
    fun blockProduct(productId: String) {
        blockedProducts.add(productId)
    }
    
    fun unblockProduct(productId: String) {
        blockedProducts.remove(productId)
    }
    
    private fun filterBlockedProducts(products: List<Product>): List<Product> {
        return products.filter { product ->
            !blockedProducts.contains(product.id)
        }
    }
    
    fun getCustomProducts(): List<Product> = customProducts[selectedStoreType] ?: emptyList()
    
    fun getAllProducts(): List<Product> = getAllProductsForCurrentStore()
}