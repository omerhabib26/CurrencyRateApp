package com.currencyapp.domain.model

data class CurrencyRate(
    val base: String = "",
    val date: String = "",
    val rates: Map<String, Double> = mapOf(),
)
