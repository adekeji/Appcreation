# TechParts Store - Android E-commerce App

A modern Android e-commerce application for buying computer and laptop parts, built with Jetpack Compose, MVVM architecture, and following Material Design 3 principles.

## Features

### 🛍️ Core E-commerce Features
- **Product Catalog**: Browse computers, laptops, and individual components
- **Category Filtering**: Filter products by processors, graphics cards, memory, storage, motherboards, laptops, desktops, and accessories
- **Search Functionality**: Search for specific products by name or description
- **Product Details**: Detailed product information with specifications, ratings, and reviews
- **Shopping Cart**: Add items to cart, modify quantities, and manage cart contents
- **Stock Management**: Real-time stock status and quantity tracking

### 🎨 Modern UI/UX
- **Material Design 3**: Latest Material You design system
- **Jetpack Compose**: Modern declarative UI toolkit
- **Dark/Light Theme**: System-aware theming
- **Responsive Design**: Optimized for different screen sizes
- **Smooth Animations**: Engaging user interactions

### 🏗️ Technical Architecture
- **MVVM Pattern**: Clean separation of concerns
- **Repository Pattern**: Centralized data management
- **Dependency Injection**: Hilt for DI
- **Room Database**: Local data persistence
- **Coroutines & Flow**: Reactive programming
- **Navigation Component**: Type-safe navigation

## Tech Stack

### Core Technologies
- **Kotlin**: Programming language
- **Jetpack Compose**: UI framework
- **Android Architecture Components**: ViewModel, LiveData, Room
- **Hilt**: Dependency injection
- **Navigation Compose**: Navigation framework
- **Room**: Local database
- **Retrofit**: Networking (ready for API integration)
- **Coil**: Image loading
- **Material Design 3**: Design system

### Architecture Components
- **Repository Pattern**: Data layer abstraction
- **MVVM**: Presentation layer architecture
- **Use Cases**: Business logic encapsulation
- **State Management**: Compose state handling

## Project Structure

```
app/
├── src/main/java/com/techparts/store/
│   ├── data/
│   │   ├── database/           # Room database, DAOs, converters
│   │   ├── model/             # Data models and entities
│   │   └── repository/        # Repository implementations
│   ├── di/                    # Dependency injection modules
│   ├── ui/
│   │   ├── screen/           # Compose screens
│   │   ├── theme/            # App theming
│   │   └── viewmodel/        # ViewModels
│   ├── MainActivity.kt       # Main activity with navigation
│   └── TechPartsApplication.kt # Application class
├── src/main/res/             # Resources (strings, colors, themes)
└── build.gradle.kts          # App-level build configuration
```

## Getting Started

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or later
- Android SDK 34
- Kotlin 1.9.10 or later
- Gradle 8.2 or later

### Installation
1. Clone the repository
2. Open the project in Android Studio
3. Sync the project with Gradle files
4. Run the app on an emulator or physical device

### Sample Data
The app comes with pre-loaded sample data including:
- Intel Core i7-13700K processor
- NVIDIA RTX 4080 graphics card
- Corsair Vengeance RGB Pro 32GB memory
- Samsung 980 PRO 2TB SSD
- MacBook Pro 16-inch M3

## Key Features Implementation

### Product Management
- **Product Entity**: Complete product model with specifications, pricing, and inventory
- **Category System**: Organized product categorization
- **Search & Filter**: Real-time search and category-based filtering
- **Stock Tracking**: Inventory management with stock levels

### Shopping Cart
- **Cart Management**: Add, remove, and update cart items
- **Quantity Control**: Increment/decrement item quantities
- **Price Calculation**: Real-time total calculation
- **Persistence**: Cart data persisted locally

### User Interface
- **Home Screen**: Product grid with search and category filters
- **Product Detail**: Comprehensive product information page
- **Cart Screen**: Shopping cart management interface
- **Navigation**: Bottom navigation with seamless transitions

## Database Schema

### Products Table
- ID, name, description, price, image URL
- Category, brand, stock information
- Rating, review count, specifications

### Cart Items Table
- Cart item ID, product ID, quantity
- Timestamp for cart item addition

### Users Table (Ready for authentication)
- User ID, email, name, avatar URL
- Account creation timestamp

### Orders Table (Ready for order management)
- Order ID, user ID, items, total amount
- Order status, shipping address, order date

## Future Enhancements

### Backend Integration
- **REST API**: Product catalog and user management
- **Authentication**: User login/registration with Firebase or OAuth
- **Payment Processing**: Stripe or PayPal integration
- **Order Management**: Complete order lifecycle
- **Push Notifications**: Order updates and promotions

### Advanced Features
- **User Reviews**: Product rating and review system
- **Wishlist**: Save products for later
- **Price Comparison**: Compare prices across vendors
- **Recommendations**: AI-powered product suggestions
- **Offline Support**: Cached product data for offline browsing

### Azure Cloud Integration
When ready to deploy to the cloud, this app can be enhanced with:
- **Azure Cosmos DB**: Scalable product catalog storage
- **Azure Functions**: Serverless backend logic
- **Azure App Service**: Web API hosting
- **Azure Notification Hubs**: Push notifications
- **Azure Cognitive Services**: Product image recognition and search

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- Material Design 3 guidelines
- Android Jetpack Compose documentation
- Room database best practices
- Hilt dependency injection patterns
