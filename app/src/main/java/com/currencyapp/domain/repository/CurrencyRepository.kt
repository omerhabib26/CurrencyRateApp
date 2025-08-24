package com.currencyapp.domain.repository

import com.currencyapp.data.model.CurrencyRates

interface CurrencyRepository {
    suspend fun getRates(base: String): CurrencyRates
}