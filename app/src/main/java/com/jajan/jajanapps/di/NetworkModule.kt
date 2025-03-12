package com.jajan.jajanapps.di

import android.util.Log
import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.chuckerteam.chucker.api.RetentionManager
import com.jajan.jajanapps.data.product.remote.repository.IProductRepository
import com.jajan.jajanapps.data.product.remote.api.ProductRemoteSource
import com.jajan.jajanapps.data.product.remote.repository.ProductRepository
import com.jajan.jajanapps.data.store.remote.IStoreRepository
import com.jajan.jajanapps.data.store.remote.StoreRemoteSource
import com.jajan.jajanapps.data.store.remote.StoreRepository
import com.jajan.jajanapps.data.store.remote.api.IStoreService
import com.jajan.jajanapps.data.user.remote.IUserRepository
import com.jajan.jajanapps.data.user.remote.UserRemoteSource
import com.jajan.jajanapps.data.user.remote.UserRepository
import com.jajan.jajanapps.data.user.remote.api.IUserService
import com.jajan.jajanapps.utils.preferences.UserPreferences
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


val networkModule = module {
    single {
        val userPreferences = UserPreferences(androidContext())
        val chuckerCollector = ChuckerCollector(
            context = androidContext(),
            showNotification = true,
            retentionPeriod = RetentionManager.Period.ONE_HOUR
        )

        val authInterceptor = Interceptor { chain ->
            val originalRequest = chain.request()
            val newRequest = originalRequest.newBuilder()
                .header("Authorization", "Bearer ${userPreferences.getToken()}")
                .build()
            chain.proceed(newRequest)
        }

        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .connectTimeout(120, TimeUnit.SECONDS)
            .readTimeout(120, TimeUnit.SECONDS)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("https://jajan-database-production.up.railway.app")
            .addConverterFactory(GsonConverterFactory.create())
            .client(get())
            .build()
    }

    single { get<Retrofit>().create(IUserService::class.java) }
    single { get<Retrofit>().create(IStoreService::class.java) }
}

val repositoryModule = module {
    single { UserRemoteSource(get(), get()) }
    factory<IUserRepository> { UserRepository(get()) }
    single { ProductRemoteSource(get()) }
    factory<IProductRepository> { ProductRepository(get()) }
    single { StoreRemoteSource(get()) }
    factory<IStoreRepository> { StoreRepository(get()) }
}

val userModule = module {
    single { UserPreferences(get())}
}