package com.jajan.jajanapps.di

import com.chuckerteam.chucker.api.ChuckerCollector
import com.chuckerteam.chucker.api.ChuckerInterceptor
import com.chuckerteam.chucker.api.RetentionManager
import com.jajan.jajanapps.data.product.remote.api.IProductService
import com.jajan.jajanapps.data.product.remote.api.ProductRemoteSource
import com.jajan.jajanapps.data.product.remote.remotemediator.ProductRemoteMediator
import com.jajan.jajanapps.data.product.remote.repository.IProductRepository
import com.jajan.jajanapps.data.product.remote.repository.ProductRepository
import com.jajan.jajanapps.data.store.remote.IStoreRepository
import com.jajan.jajanapps.data.store.remote.StoreRemoteSource
import com.jajan.jajanapps.data.store.remote.StoreRepository
import com.jajan.jajanapps.data.store.remote.api.IStoreService
import com.jajan.jajanapps.data.user.remote.IUserRepository
import com.jajan.jajanapps.data.user.remote.UserRemoteSource
import com.jajan.jajanapps.data.user.remote.UserRepository
import com.jajan.jajanapps.data.user.remote.api.IUserService
import com.jajan.jajanapps.utils.preferences.ResponsePreferences
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


val networkModule = module {
    single {
        val responsePreferences = ResponsePreferences(androidContext())
        val chuckerCollector = ChuckerCollector(
            context = androidContext(),
            showNotification = true,
            retentionPeriod = RetentionManager.Period.ONE_HOUR
        )

        val chuckerInterceptor = ChuckerInterceptor.Builder(androidContext())
            .collector(chuckerCollector)
            .alwaysReadResponseBody(true)
            .build()

        val authInterceptor = Interceptor { chain ->
            val originalRequest = chain.request()
            val newRequest = originalRequest.newBuilder()
                .header("Authorization", "Bearer ${responsePreferences.getToken()}")
                .build()
            chain.proceed(newRequest)
        }

        OkHttpClient.Builder()
            .addInterceptor(authInterceptor)
            .addInterceptor(chuckerInterceptor)
            .connectTimeout(120, TimeUnit.SECONDS)
            .readTimeout(120, TimeUnit.SECONDS)
            .build()
    }

    single {
        Retrofit.Builder()
            .baseUrl("http://192.168.1.19:8080/")
            .addConverterFactory(GsonConverterFactory.create())
            .client(get())
            .build()
    }

    single { get<Retrofit>().create(IUserService::class.java) }
    single { get<Retrofit>().create(IStoreService::class.java) }
    single { get<Retrofit>().create(IProductService::class.java) }
}

val repositoryModule = module {
    single { UserRemoteSource(get(), get()) }
    factory<IUserRepository> { UserRepository(get()) }
    single { ProductRemoteSource(get()) }
    single { ProductRemoteMediator(get(), get(), get()) }
    factory<IProductRepository> { ProductRepository(get(), get(),get(), get()) }
    single { StoreRemoteSource(get(), get()) }
    factory<IStoreRepository> { StoreRepository(get()) }
}

val userModule = module {
    single { ResponsePreferences(get())}
}
