package com.currencyapp.domain.usecase

import com.currencyapp.data.model.CurrencyRates
import com.currencyapp.domain.repository.CurrencyRepository

class GetLatestRatesUseCase(private val repository: CurrencyRepository) {

    suspend operator fun invoke(base: String = "USD"): CurrencyRates {
        return repository.getRates(base)
    }
}
