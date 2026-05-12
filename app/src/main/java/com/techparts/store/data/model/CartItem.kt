package com.techparts.store.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey
    val id: String,
    val productId: String,
    val quantity: Int,
    val addedAt: Long = System.currentTimeMillis()
)
