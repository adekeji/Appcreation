package com.techparts.store.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.techparts.store.data.model.CartItem
import com.techparts.store.data.model.Product
import com.techparts.store.data.model.User
import com.techparts.store.data.model.Order

@Database(
    entities = [Product::class, CartItem::class, User::class, Order::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class TechPartsDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun cartDao(): CartDao
    abstract fun userDao(): UserDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var INSTANCE: TechPartsDatabase? = null

        fun getDatabase(context: Context): TechPartsDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TechPartsDatabase::class.java,
                    "tech-parts_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
