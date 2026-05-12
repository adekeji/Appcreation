package com.techparts.store.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "products")
data class Product(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val imageUrl: String,
    val category: ProductCategory,
    val brand: String,
    val inStock: Boolean,
    val stockQuantity: Int,
    val rating: Float,
    val reviewCount: Int,
    val specifications: Map<String, String> = emptyMap()
)

@Serializable
enum class ProductCategory {
    PROCESSORS,
    GRAPHICS_CARDS,
    MEMORY,
    STORAGE,
    MOTHERBOARDS,
    LAPTOPS,
    DESKTOPS,
    ACCESSORIES
}
