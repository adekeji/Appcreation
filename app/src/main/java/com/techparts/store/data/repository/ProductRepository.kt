package com.techparts.store.data.repository

import com.techparts.store.data.database.ProductDao
import com.techparts.store.data.model.Product
import com.techparts.store.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor(
    private val productDao: ProductDao
) {
    fun getAllProducts(): Flow<List<Product>> = productDao.getAllProducts()

    fun getProductsByCategory(category: ProductCategory): Flow<List<Product>> =
        productDao.getProductsByCategory(category)

    suspend fun getProductById(id: String): Product? = productDao.getProductById(id)

    fun searchProducts(query: String): Flow<List<Product>> =
        productDao.searchProducts("%$query%")

    suspend fun insertProducts(products: List<Product>) = productDao.insertProducts(products)

    suspend fun updateProduct(product: Product) = productDao.updateProduct(product)

    suspend fun deleteProduct(product: Product) = productDao.deleteProduct(product)

    // Sample data for demonstration
    suspend fun loadSampleData() {
        val sampleProducts = listOf(
            Product(
                id = "1",
                name = "Intel Core i7-13700K",
                description = "High-performance desktop processor with 16 cores and 24 threads",
                price = 399.99,
                imageUrl = "https://example.com/i7-13700k.jpg",
                category = ProductCategory.PROCESSORS,
                brand = "Intel",
                inStock = true,
                stockQuantity = 25,
                rating = 4.8f,
                reviewCount = 1250,
                specifications = mapOf(
                    "Cores" to "16",
                    "Threads" to "24",
                    "Base Clock" to "3.4 GHz",
                    "Boost Clock" to "5.4 GHz"
                )
            ),
            Product(
                id = "2",
                name = "NVIDIA RTX 4080",
                description = "Top-tier graphics card for gaming and content creation",
                price = 1199.99,
                imageUrl = "https://example.com/rtx4080.jpg",
                category = ProductCategory.GRAPHICS_CARDS,
                brand = "NVIDIA",
                inStock = true,
                stockQuantity = 15,
                rating = 4.9f,
                reviewCount = 890,
                specifications = mapOf(
                    "VRAM" to "16GB GDDR6X",
                    "Base Clock" to "2205 MHz",
                    "Boost Clock" to "2505 MHz",
                    "Memory Interface" to "256-bit"
                )
            ),
            Product(
                id = "3",
                name = "Corsair Vengeance RGB Pro 32GB",
                description = "High-speed DDR4 memory with RGB lighting",
                price = 149.99,
                imageUrl = "https://example.com/corsair-ram.jpg",
                category = ProductCategory.MEMORY,
                brand = "Corsair",
                inStock = true,
                stockQuantity = 50,
                rating = 4.7f,
                reviewCount = 2100,
                specifications = mapOf(
                    "Capacity" to "32GB (2x16GB)",
                    "Speed" to "DDR4-3200",
                    "Latency" to "CL16",
                    "Voltage" to "1.35V"
                )
            ),
            Product(
                id = "4",
                name = "Samsung 980 PRO 2TB",
                description = "Ultra-fast NVMe SSD for gaming and professional work",
                price = 199.99,
                imageUrl = "https://example.com/samsung-ssd.jpg",
                category = ProductCategory.STORAGE,
                brand = "Samsung",
                inStock = true,
                stockQuantity = 30,
                rating = 4.9f,
                reviewCount = 1560,
                specifications = mapOf(
                    "Capacity" to "2TB",
                    "Interface" to "PCIe 4.0 x4",
                    "Sequential Read" to "7,000 MB/s",
                    "Sequential Write" to "6,900 MB/s"
                )
            ),
            Product(
                id = "5",
                name = "MacBook Pro 16-inch M3",
                description = "Powerful laptop for professionals with M3 chip",
                price = 2499.99,
                imageUrl = "https://example.com/macbook-pro.jpg",
                category = ProductCategory.LAPTOPS,
                brand = "Apple",
                inStock = true,
                stockQuantity = 8,
                rating = 4.8f,
                reviewCount = 450,
                specifications = mapOf(
                    "Processor" to "Apple M3",
                    "RAM" to "18GB",
                    "Storage" to "512GB SSD",
                    "Display" to "16.2-inch Liquid Retina XDR"
                )
            )
        )
        insertProducts(sampleProducts)
    }
}
