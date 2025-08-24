package com.currencyapp

import app.cash.turbine.test
import com.currencyapp.domain.interactor.CurrencyInteractor
import com.currencyapp.domain.model.CurrencyRate
import com.currencyapp.presentation.viewmodel.CurrencyUiState
import com.currencyapp.presentation.viewmodel.CurrencyViewModel
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class CurrencyViewModelTest {
    private lateinit var viewModel: CurrencyViewModel
    private lateinit var interactor: CurrencyInteractor

    val mockCurrencyRate = CurrencyRate(
        date = "2025-08-24",
        base = "USD",
        rates = mapOf(
            "AUD" to 1.5565,
            "BGN" to 1.6849,
            "BRL" to 5.4671,
        )
    )

    @Before
    fun setup() {
        interactor = mockk()
        viewModel = CurrencyViewModel(interactor)
    }

    @Test
    fun `fetchRates emits Loading then Success`() = runTest {
        coEvery { interactor.getLatestRates("USD") } returns flowOf(mockCurrencyRate)

        viewModel.fetchRates("USD")

        viewModel.uiState.test {
            assertEquals(CurrencyUiState.Loading, awaitItem())
            val successState = awaitItem() as CurrencyUiState.Success
            assertEquals("USD", successState.base)
            assertEquals(mockCurrencyRate.rates.toList()[0].second, successState.rates[0].second)
        }
    }
}