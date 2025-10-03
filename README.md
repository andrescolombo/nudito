# 🛒 Nuditos - Lista Inteligente de Compras

Una aplicación moderna de Android desarrollada en Kotlin para gestionar tu lista de compras del supermercado de manera inteligente y eficiente.

## ✨ Características Principales

### 🎯 **Funcionalidades Core**
- **Lista de productos predefinida** organizada por categorías
- **Interfaz intuitiva** con switches para marcar/desmarcar productos
- **Persistencia de datos** - tus selecciones se guardan automáticamente
- **Estadísticas de compras** - lleva el control de productos comprados
- **Compartir lista** - envía tu lista por WhatsApp, email, etc.

### 🎨 **Diseño Moderno**
- **Material Design 3** con animaciones fluidas
- **Collapsing Toolbar** con estadísticas en tiempo real
- **Cards elegantes** para cada producto
- **Tema cohesivo** con colores cálidos y profesionales
- **Animaciones suaves** para mejor experiencia de usuario

### 🔧 **Funcionalidades Avanzadas**
- **Notificaciones inteligentes** - recordatorios cuando sales de la app
- **Mensaje de bienvenida** para nuevos usuarios
- **Contador en tiempo real** de productos seleccionados
- **Botón de completar compra** con celebración animada
- **Arquitectura MVVM** para código mantenible

## 📱 Capturas de Pantalla

La aplicación presenta:
- Header expandible con gradiente y estadísticas
- Lista organizada en dos columnas para mejor aprovechamiento del espacio
- Switches con colores personalizados (verde cuando está activo)
- FAB para compartir la lista rápidamente
- Animaciones de entrada y feedback visual

## 🏗️ Arquitectura Técnica

### **Patrón MVVM**
```
📁 data/
├── Product.kt (Modelo de datos)
├── ProductCategory.kt (Enum de categorías)
└── ProductRepository.kt (Fuente de datos)

📁 viewmodel/
└── ShoppingListViewModel.kt (Lógica de negocio)

📁 adapter/
└── ProductAdapter.kt (RecyclerView adapter)

📁 utils/
├── PreferencesManager.kt (Persistencia)
├── NotificationHelper.kt (Notificaciones)
└── AnimationUtils.kt (Animaciones)
```

### **Tecnologías Utilizadas**
- **Kotlin** - Lenguaje principal
- **Material Design 3** - Componentes de UI
- **RecyclerView** - Listas eficientes
- **ViewModel & LiveData** - Arquitectura reactiva
- **SharedPreferences** - Almacenamiento local
- **Notifications API** - Recordatorios
- **Animation APIs** - Experiencia fluida

## 🛍️ Productos Incluidos

### Columna Izquierda:
- 🥶 **Congelados y fríos**: Crema, huevos, queso, fiambres, comida congelada
- 🍎 **Frutas y panadería**: Fruta, panadería, mermeladas, galletas
- ☕ **Desayuno y básicos**: Cereal, café, cacao, mantequilla, jugos
- 🌾 **Despensa seca**: Harina
- 🍅 **Salsas y otros**: Salsas, fiambres

### Columna Derecha:
- 🥩 **Carnicería y frescos**: Carnes, aves, verduras, patatas, cebollas, leche, pescado
- 🍚 **Despensa seca**: Arroz, fideos, espaguetis, sopas
- 🌿 **Condimentos**: Aceite, pimienta, sal, especias, mostaza, azúcar, té, vinagre
- 🧼 **Higiene y limpieza**: Jabón, shampoo, papel higiénico, detergente, suavizante

## 🚀 Mejoras Implementadas

### **Arquitectura**
- ✅ Migración a patrón MVVM
- ✅ Separación de responsabilidades
- ✅ Repositorio de datos estructurado
- ✅ ViewModels con LiveData

### **UI/UX**
- ✅ Diseño completamente renovado
- ✅ Collapsing Toolbar con estadísticas
- ✅ RecyclerView para mejor rendimiento
- ✅ Animaciones fluidas y feedback visual
- ✅ Cards modernas para productos

### **Funcionalidades**
- ✅ Persistencia de selecciones
- ✅ Estadísticas de compras
- ✅ Compartir lista formateada
- ✅ Notificaciones de recordatorio
- ✅ Mensaje de bienvenida

### **Rendimiento**
- ✅ RecyclerView con DiffUtil
- ✅ ViewBinding para mejor performance
- ✅ Optimizaciones de ProGuard
- ✅ Gestión eficiente de memoria

## 📋 Requisitos del Sistema

- **Android 8.0** (API 26) o superior
- **Espacio**: ~10 MB
- **Permisos**: 
  - Notificaciones (para recordatorios)
  - Vibración (feedback táctil)

## 🔧 Configuración de Desarrollo

### Dependencias Principales:
```kotlin
// Material Design
implementation("com.google.android.material:material:1.12.0")

// Architecture Components
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.6")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.6")

// RecyclerView
implementation("androidx.recyclerview:recyclerview:1.3.2")

// Animations
implementation("androidx.dynamicanimation:dynamicanimation:1.0.0")
```

### Configuración del Proyecto:
- **Compile SDK**: 34
- **Min SDK**: 26
- **Target SDK**: 34
- **Kotlin**: 1.9.20
- **Gradle**: 8.8.0

## 🎯 Próximas Mejoras

- [ ] Modo oscuro
- [ ] Productos personalizados
- [ ] Sincronización en la nube
- [ ] Widget para pantalla principal
- [ ] Recordatorios programados
- [ ] Historial de compras
- [ ] Categorías personalizables

## 📄 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo `LICENSE` para más detalles.

## 👨‍💻 Desarrollo

Desarrollado con ❤️ usando las mejores prácticas de Android y Material Design.

---

**¿Te gusta Nuditos?** ⭐ ¡Dale una estrella al repositorio!
