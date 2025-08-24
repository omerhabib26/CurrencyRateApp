package com.currencyapp.data.remote

import com.currencyapp.data.model.CurrencyRates
import retrofit2.http.GET
import retrofit2.http.Query

interface CurrencyApiService {

    // Get the latest currency exchange rates
    @GET("latest")
    suspend fun getLatestRates(@Query("base") base: String): CurrencyRates
}
