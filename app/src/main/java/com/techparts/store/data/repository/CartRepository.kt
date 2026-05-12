package com.techparts.store.data.repository

import com.techparts.store.data.database.CartDao
import com.techparts.store.data.model.CartItem
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CartRepository @Inject constructor(
    private val cartDao: CartDao
) {
    fun getAllCartItems(): Flow<List<CartItem>> = cartDao.getAllCartItems()

    suspend fun addToCart(productId: String, quantity: Int = 1) {
        val existingItem = cartDao.getCartItemByProductId(productId)
        if (existingItem != null) {
            cartDao.updateCartItem(existingItem.copy(quantity = existingItem.quantity + quantity))
        } else {
            cartDao.insertCartItem(
                CartItem(
                    id = UUID.randomUUID().toString(),
                    productId = productId,
                    quantity = quantity
                )
            )
        }
    }

    suspend fun updateCartItemQuantity(productId: String, quantity: Int) {
        val existingItem = cartDao.getCartItemByProductId(productId)
        if (existingItem != null) {
            if (quantity <= 0) {
                cartDao.deleteCartItem(existingItem)
            } else {
                cartDao.updateCartItem(existingItem.copy(quantity = quantity))
            }
        }
    }

    suspend fun removeFromCart(productId: String) {
        val existingItem = cartDao.getCartItemByProductId(productId)
        if (existingItem != null) {
            cartDao.deleteCartItem(existingItem)
        }
    }

    suspend fun clearCart() = cartDao.clearCart()
}
