package com.example.resortweather.di

import FridgeScreenViewModel
import multi.hornet.fridge_planner.data.remote.api.ProductApi
import multi.hornet.fridge_planner.data.remote.config.ApiClient
import multi.hornet.fridge_planner.data.remote.data_source.ProductSource
import multi.hornet.fridge_planner.data.repository.ProductRepository
import multi.hornet.fridge_planner.presenter.view_model.ProductCategoryViewModel
import multi.hornet.fridge_planner.presenter.view_model.ProductViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single { ApiClient() }
    single { get<ApiClient>().createSession().create(ProductApi::class.java) }

    single { ProductSource(get()) }
    single { ProductRepository(get()) }
    single { ProductViewModel(get()) }

    viewModel { ProductCategoryViewModel(get(), get()) }
    viewModel { FridgeScreenViewModel(get(), get()) }
}