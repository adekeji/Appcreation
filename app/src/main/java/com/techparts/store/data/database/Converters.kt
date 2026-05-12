package com.techparts.store.data.database

import androidx.room.TypeConverter
import com.techparts.store.data.model.CartItem
import com.techparts.store.data.model.OrderStatus
import com.techparts.store.data.model.ProductCategory
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.builtins.MapSerializer
import kotlinx.serialization.builtins.serializer
import kotlinx.serialization.json.Json

class Converters {

    @TypeConverter
    fun fromProductCategory(category: ProductCategory): String = category.name

    @TypeConverter
    fun toProductCategory(category: String): ProductCategory = ProductCategory.valueOf(category)

    @TypeConverter
    fun fromOrderStatus(status: OrderStatus): String = status.name

    @TypeConverter
    fun toOrderStatus(status: String): OrderStatus = OrderStatus.valueOf(status)

    @TypeConverter
    fun fromStringMap(value: Map<String, String>): String =
        json.encodeToString(stringMapSerializer, value)

    @TypeConverter
    fun toStringMap(value: String): Map<String, String> =
        json.decodeFromString(stringMapSerializer, value)

    @TypeConverter
    fun fromCartItemList(value: List<CartItem>): String =
        json.encodeToString(cartItemListSerializer, value)

    @TypeConverter
    fun toCartItemList(value: String): List<CartItem> =
        json.decodeFromString(cartItemListSerializer, value)

    private companion object {
        private val json = Json { ignoreUnknownKeys = true }
        private val stringMapSerializer =
            MapSerializer(String.serializer(), String.serializer())
        private val cartItemListSerializer = ListSerializer(CartItem.serializer())
    }
}
