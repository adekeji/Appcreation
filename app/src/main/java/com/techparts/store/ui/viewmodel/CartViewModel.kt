package com.techparts.store.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techparts.store.data.model.CartItem
import com.techparts.store.data.model.Product
import com.techparts.store.data.repository.CartRepository
import com.techparts.store.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository,
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.getAllCartItems(),
                productRepository.getAllProducts()
            ) { cartItems, products ->
                val cartWithProducts = cartItems.map { cartItem ->
                    val product = products.find { it.id == cartItem.productId }
                    CartItemWithProduct(cartItem, product)
                }.filter { it.product != null }

                val totalAmount = cartWithProducts.sumOf { 
                    (it.product?.price ?: 0.0) * it.cartItem.quantity 
                }

                CartUiState(
                    cartItems = cartWithProducts,
                    totalAmount = totalAmount,
                    isLoading = false
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }

    fun updateQuantity(productId: String, quantity: Int) {
        viewModelScope.launch {
            try {
                cartRepository.updateCartItemQuantity(productId, quantity)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to update quantity: ${e.message}"
                )
            }
        }
    }

    fun removeFromCart(productId: String) {
        viewModelScope.launch {
            try {
                cartRepository.removeFromCart(productId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to remove item: ${e.message}"
                )
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            try {
                cartRepository.clearCart()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to clear cart: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class CartUiState(
    val cartItems: List<CartItemWithProduct> = emptyList(),
    val totalAmount: Double = 0.0,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)

data class CartItemWithProduct(
    val cartItem: CartItem,
    val product: Product?
)
