package com.jajan.jajanapps.base.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jajan.jajanapps.data.product.local.ProductDao
import com.jajan.jajanapps.data.product.local.ProductRemoteKeysDao
import com.jajan.jajanapps.data.product.model.entity.ProductEntity
import com.jajan.jajanapps.data.product.model.entity.ProductRemoteKeysEntity
import com.jajan.jajanapps.data.store.local.StoreDao
import com.jajan.jajanapps.data.store.model.entity.StoreEntity

@Database(entities = [StoreEntity::class, ProductEntity::class, ProductRemoteKeysEntity::class], version = 3, exportSchema = false)
abstract class JajanDatabase: RoomDatabase() {
    abstract fun storeDao(): StoreDao
    abstract fun productDao(): ProductDao
    abstract fun productRemoteKeysDao(): ProductRemoteKeysDao
//    companion object {
//        @Volatile
//        private var instance: JajanDatabase? = null
//
//        fun getInstance(context: Context): JajanDatabase {
//            return instance ?: synchronized(this) {
//                instance ?: Room.databaseBuilder(
//                    context.applicationContext,
//                    JajanDatabase::class.java,
//                    "jajan.db"
//                ).build().also { instance = it }
//            }
//        }
//    }
}