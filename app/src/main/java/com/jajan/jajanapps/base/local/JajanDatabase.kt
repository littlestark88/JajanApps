package com.jajan.jajanapps.base.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.jajan.jajanapps.data.store.local.StoreDao
import com.jajan.jajanapps.data.store.model.entity.StoreEntity

@Database(entities = [StoreEntity::class], version = 1, exportSchema = false)
abstract class JajanDatabase: RoomDatabase() {
    abstract fun storeDao(): StoreDao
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