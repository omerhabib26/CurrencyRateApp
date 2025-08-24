package com.currencyapp.di

import com.currencyapp.data.remote.CurrencyApiService
import com.currencyapp.data.repository.CurrencyRepositoryImp
import com.currencyapp.domain.interactor.CurrencyInteractor
import com.currencyapp.domain.repository.CurrencyRepository
import com.currencyapp.domain.usecase.GetLatestRatesUseCase
import com.currencyapp.presentation.viewmodel.CurrencyViewModel

class DependencyInjector {

    // API Service
    val currencyApiService: CurrencyApiService by lazy {
        RetrofitClient.retrofit.create(CurrencyApiService::class.java)
    }

    // Repository
    val currencyRepository: CurrencyRepository by lazy {
        CurrencyRepositoryImp(currencyApiService)
    }

    // UseCases
    val getLatestRatesUseCase: GetLatestRatesUseCase by lazy {
        GetLatestRatesUseCase(currencyRepository)
    }

    // Interactor
    val currencyInteractor: CurrencyInteractor by lazy {
        CurrencyInteractor(getLatestRatesUseCase)
    }

    // ViewModel
    val currencyViewModel: CurrencyViewModel by lazy {
        CurrencyViewModel(currencyInteractor)
    }
}
