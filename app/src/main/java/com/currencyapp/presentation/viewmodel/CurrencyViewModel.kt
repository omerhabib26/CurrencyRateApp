package com.currencyapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.currencyapp.domain.interactor.CurrencyInteractor
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CurrencyViewModel(
    private val currencyInteractor: CurrencyInteractor
) : ViewModel() {
    private val _uiState = MutableStateFlow<CurrencyUiState>(CurrencyUiState.Loading)
    val uiState: StateFlow<CurrencyUiState> = _uiState

    private var pollingJob: Job? = null
    private var counter = 0.01

    fun fetchRates(base: String) {
        pollingJob?.cancel()
        pollingJob = viewModelScope.launch {
            currencyInteractor.getLatestRates(base).onStart {
                _uiState.value = CurrencyUiState.Loading
            }.catch {
                _uiState.value = CurrencyUiState.Error(
                    message = "Something went Wrong"
                )
            }.collect { result ->
                _uiState.value = CurrencyUiState.Success(
                    base = result.base,
                    date = result.date,
                    rates = result.rates.toList()
                )
            }
        }
    }

    fun stopPolling() {
        pollingJob?.cancel()
    }
}
