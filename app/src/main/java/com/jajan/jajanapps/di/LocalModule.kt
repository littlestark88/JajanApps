package com.jajan.jajanapps.di

import androidx.room.Room
import com.jajan.jajanapps.base.local.JajanDatabase
import com.jajan.jajanapps.data.product.local.ProductLocalSource
import com.jajan.jajanapps.data.store.local.StoreLocalSource
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val localModule = module {
    factory { StoreLocalSource(get()) }
    factory { ProductLocalSource(get()) }
}

val databaseModule = module {
    single { get<JajanDatabase>().storeDao() }
    single { get<JajanDatabase>().productDao() }
    single { get<JajanDatabase>().productRemoteKeysDao() }
    single {
        Room.databaseBuilder(
            androidContext(),
            JajanDatabase::class.java,
            "jajan.db"
        ).fallbackToDestructiveMigration().build()
    }
}