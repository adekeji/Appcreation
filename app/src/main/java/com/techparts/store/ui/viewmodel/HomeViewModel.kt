package com.techparts.store.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techparts.store.data.model.Product
import com.techparts.store.data.model.ProductCategory
import com.techparts.store.data.repository.ProductRepository
import com.techparts.store.data.repository.CartRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository: CartRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        loadInitialData()
        observeProducts()
    }

    private fun loadInitialData() {
        viewModelScope.launch {
            try {
                productRepository.loadSampleData()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load data: ${e.message}"
                )
            }
        }
    }

    private fun observeProducts() {
        viewModelScope.launch {
            productRepository.getAllProducts().collect { products ->
                _uiState.value = _uiState.value.copy(
                    products = products,
                    isLoading = false
                )
            }
        }
    }

    fun searchProducts(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            if (query.isBlank()) {
                productRepository.getAllProducts().collect { products ->
                    _uiState.value = _uiState.value.copy(products = products)
                }
            } else {
                productRepository.searchProducts(query).collect { products ->
                    _uiState.value = _uiState.value.copy(products = products)
                }
            }
        }
    }

    fun filterByCategory(category: ProductCategory?) {
        viewModelScope.launch {
            if (category == null) {
                productRepository.getAllProducts().collect { products ->
                    _uiState.value = _uiState.value.copy(products = products, selectedCategory = null)
                }
            } else {
                productRepository.getProductsByCategory(category).collect { products ->
                    _uiState.value = _uiState.value.copy(products = products, selectedCategory = category)
                }
            }
        }
    }

    fun addToCart(productId: String) {
        viewModelScope.launch {
            try {
                cartRepository.addToCart(productId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to add to cart: ${e.message}"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}

data class HomeUiState(
    val products: List<Product> = emptyList(),
    val selectedCategory: ProductCategory? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
