package com.jajan.jajanapps.di

import androidx.room.Room
import com.jajan.jajanapps.base.local.JajanDatabase
import com.jajan.jajanapps.data.store.local.StoreLocalSource
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val localModule = module {
//    single { get<JajanDatabase>().storeDao() }
    factory { StoreLocalSource(get()) }
}

val databaseModule = module {
    single { get<JajanDatabase>().storeDao() }
    single {
        Room.databaseBuilder(
            androidContext(),
            JajanDatabase::class.java,
            "jajan.db"
        ).fallbackToDestructiveMigration().build()
    }
}