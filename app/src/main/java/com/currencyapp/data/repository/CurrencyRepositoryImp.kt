package com.currencyapp.data.repository

import com.currencyapp.data.model.CurrencyRates
import com.currencyapp.data.remote.CurrencyApiService
import com.currencyapp.domain.repository.CurrencyRepository

class CurrencyRepositoryImp(
    private val currencyApiService: CurrencyApiService,
    private val clock: () -> Long = { System.currentTimeMillis() }
) : CurrencyRepository {

    private var cache: CurrencyRates? = null
    private var lastFetchTime: Long = 0L
    private val cacheDuration = 5_000L

    override suspend fun getRates(base: String): CurrencyRates {
        val currentTime = clock()
        synchronized(this) {
            cache?.let {
                if ((currentTime - lastFetchTime) < cacheDuration) {
                    return it
                }
            }
        }
        val newResponse = currencyApiService.getLatestRates(base)
        synchronized(this) {
            cache = newResponse
            lastFetchTime = currentTime
        }
        return newResponse
    }
}
