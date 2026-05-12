package com.techparts.store.di

import android.content.Context
import androidx.room.Room
import com.techparts.store.data.database.TechPartsDatabase
import com.techparts.store.data.database.ProductDao
import com.techparts.store.data.database.CartDao
import com.techparts.store.data.database.UserDao
import com.techparts.store.data.database.OrderDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): TechPartsDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            TechPartsDatabase::class.java,
            "tech-parts_database"
        ).build()
    }

    @Provides
    fun provideProductDao(database: TechPartsDatabase): ProductDao = database.productDao()

    @Provides
    fun provideCartDao(database: TechPartsDatabase): CartDao = database.cartDao()

    @Provides
    fun provideUserDao(database: TechPartsDatabase): UserDao = database.userDao()

    @Provides
    fun provideOrderDao(database: TechPartsDatabase): OrderDao = database.orderDao()
}
