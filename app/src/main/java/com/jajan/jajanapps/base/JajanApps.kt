package com.jajan.jajanapps.base

import android.app.Application
import com.jajan.jajanapps.di.databaseModule
import com.jajan.jajanapps.di.localModule
import com.jajan.jajanapps.di.networkModule
import com.jajan.jajanapps.di.repositoryModule
import com.jajan.jajanapps.di.useCaseModule
import com.jajan.jajanapps.di.userModule
import com.jajan.jajanapps.di.viewModelModule
import org.koin.core.context.startKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class JajanApps: Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@JajanApps)
            modules(
                listOf(
                    networkModule,
                    repositoryModule,
                    useCaseModule,
                    repositoryModule,
                    viewModelModule,
                    userModule,
                    localModule,
                    databaseModule
                )
            )
        }
    }
}