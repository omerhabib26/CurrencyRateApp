package com.currencyapp.data.model

import com.google.gson.annotations.SerializedName
import com.currencyapp.domain.model.CurrencyRate as DomainCurrencyRate

data class CurrencyRates(
    @SerializedName("base")
    val base: String,
    @SerializedName("date")
    val date: String,
    @SerializedName("rates")
    val rates: Map<String, Double>
) {
    fun mapToDomain() = DomainCurrencyRate(
        base = base,
        date = date,
        rates = rates,
    )
}
