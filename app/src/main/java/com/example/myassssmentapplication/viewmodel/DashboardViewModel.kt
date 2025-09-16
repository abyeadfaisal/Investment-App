package com.example.myassssmentapplication.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.myassssmentapplication.model.Entity

class DashboardViewModel : ViewModel() {

    private val _entities = MutableLiveData<List<Entity>>()
    val entities: LiveData<List<Entity>> = _entities

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init {
        loadEntities()
    }

    private fun loadEntities() {
        _isLoading.value = true
        
        // Simulate API call delay
        val sampleEntities = listOf(
            Entity("Stock", "AAPL", 150.25, "0.65%", "Shares of Apple Inc., a leading technology company known for iPhones and other consumer electronics."),
            Entity("Bond", "VBMFX", 10.75, "2.3%", "Vanguard Total Bond Market Index Fund, providing broad exposure to U.S. investment-grade bonds."),
            Entity("ETF", "SPY", 420.5, "1.5%", "SPDR S&P 500 ETF Trust, tracking the performance of the S&P 500 index of large-cap U.S. stocks."),
            Entity("Cryptocurrency", "BTC", 35000.0, "0%", "Bitcoin, the world's first and most well-known decentralized digital currency."),
            Entity("Real Estate", "VNQ", 85.75, "3.8%", "Vanguard Real Estate ETF, providing exposure to U.S. real estate investment trusts (REITs)."),
            Entity("Commodity", "GLD", 170.2, "0%", "SPDR Gold Shares, an ETF designed to track the price of gold bullion."),
            Entity("Mutual Fund", "VFIAX", 380.15, "1.8%", "Vanguard 500 Index Fund Admiral Shares, a low-cost mutual fund tracking the S&P 500 index.")
        )
        
        _entities.value = sampleEntities
        _isLoading.value = false
    }

    fun refreshEntities() {
        loadEntities()
    }
}

