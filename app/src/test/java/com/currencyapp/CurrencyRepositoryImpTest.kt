package com.currencyapp

import com.currencyapp.data.model.CurrencyRates
import com.currencyapp.data.remote.CurrencyApiService
import com.currencyapp.data.repository.CurrencyRepositoryImp
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

@ExperimentalCoroutinesApi
class CurrencyRepositoryImpTest {

    private val apiService = mockk<CurrencyApiService>()
    private lateinit var repository: CurrencyRepositoryImp

    private val baseCurrency = "USD"
    private var fakeTime = 0L
    private val fakeClock = { fakeTime }

    val mockCurrencyRate = CurrencyRates(
        date = "2025-08-24",
        base = "USD",
        rates = mapOf(
            "AUD" to 1.55,
            "BGN" to 1.68,
            "BRL" to 5.46,
        )
    )

    val secondMockCurrencyRate = CurrencyRates(
        date = "2025-08-24",
        base = "USD",
        rates = mapOf(
            "AUD" to 1.56,
            "BGN" to 1.69,
            "BRL" to 5.47,
        )
    )

    @Before
    fun setup() {
        repository = CurrencyRepositoryImp(apiService, fakeClock)
    }

    @Test
    fun `getRates return API response on first call`() = runTest {
        coEvery { apiService.getLatestRates(baseCurrency) } returns mockCurrencyRate

        val result = repository.getRates(baseCurrency)

        assertEquals(mockCurrencyRate, result)

        coVerify(exactly = 1) { apiService.getLatestRates(baseCurrency) }

    }

    @Test
    fun `getRates return cached response if within cache duration`() = runTest {

        coEvery { apiService.getLatestRates(baseCurrency) } returns mockCurrencyRate

        val firstCall = repository.getRates(baseCurrency)
        advanceTimeBy(1000)
        val secondCall = repository.getRates(baseCurrency)

        assertEquals(firstCall, secondCall)

        coVerify(exactly = 1) { apiService.getLatestRates(baseCurrency) }
    }

    @Test
    fun `getRates return new API response if cache expired`() = runTest {

        coEvery { apiService.getLatestRates(baseCurrency) } returnsMany listOf(
            mockCurrencyRate,
            secondMockCurrencyRate
        )

        val firstCall = repository.getRates(baseCurrency)
        fakeTime += 6000
        val secondCall = repository.getRates(baseCurrency)

        assertEquals(mockCurrencyRate, firstCall)
        assertEquals( secondMockCurrencyRate, secondCall)

        coVerify(exactly = 2) { apiService.getLatestRates(baseCurrency) }
    }

    @Test
    fun `getRates throw exception on API failure`() = runTest {

        coEvery { apiService.getLatestRates(baseCurrency) } throws Exception("Failed")

        try {
            repository.getRates(baseCurrency)
            assert(false)
        } catch (e: Exception) {
            assertEquals(e.message, "Failed")
        }
    }
}
