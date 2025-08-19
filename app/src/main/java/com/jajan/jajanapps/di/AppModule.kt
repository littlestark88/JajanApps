package com.jajan.jajanapps.di


import com.jajan.jajanapps.domain.product.IProductUseCase
import com.jajan.jajanapps.domain.product.ProductInteractor
import com.jajan.jajanapps.domain.store.IStoreUseCase
import com.jajan.jajanapps.domain.store.StoreInteractor
import com.jajan.jajanapps.domain.user.IUserUseCase
import com.jajan.jajanapps.domain.user.UserInteractor
import com.jajan.jajanapps.presentation.product.viewmodel.ProductViewModel
import com.jajan.jajanapps.presentation.store.viewmodel.StoreViewModel
import com.jajan.jajanapps.presentation.user.viewmodel.UserViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val useCaseModule = module {
    factory<IUserUseCase> { UserInteractor(get()) }
    factory<IProductUseCase> { ProductInteractor(get(), get()) }
    factory<IStoreUseCase> { StoreInteractor(get(), get()) }
}

val viewModelModule = module {
    viewModel { UserViewModel(get()) }
    viewModel { ProductViewModel(get()) }
    viewModel { StoreViewModel(get()) }
}