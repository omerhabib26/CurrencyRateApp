package com.currencyapp.domain.interactor

import com.currencyapp.domain.model.CurrencyRate
import com.currencyapp.domain.usecase.GetLatestRatesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.isActive

class CurrencyInteractor(
    private val getLatestRatesUseCase: GetLatestRatesUseCase
) {
    fun getLatestRates(base: String): Flow<CurrencyRate> {
        return flow {
            while (currentCoroutineContext().isActive) {
                emit(getLatestRatesUseCase(base).mapToDomain())
                delay(1000)
            }
        }.flowOn(Dispatchers.IO)
    }
}
