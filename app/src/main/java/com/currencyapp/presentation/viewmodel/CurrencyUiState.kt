package com.currencyapp.presentation.viewmodel

sealed class CurrencyUiState {

    object Loading : CurrencyUiState()

    data class Success(
        val base: String,
        val date: String,
        val rates: List<Pair<String, Double>>,
    ) : CurrencyUiState()

    data class Error(
        val message: String
    ) : CurrencyUiState()
}
