package com.example.currencyconverter.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.currencyconverter.data.CurrencyRepository
import com.example.currencyconverter.utils.CurrencyConverter

class CurrencyViewModel : ViewModel() {
    
    private val _conversionResult = MutableLiveData<String>()
    val conversionResult: LiveData<String> = _conversionResult
    
    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage
    
    fun convertCurrency(amount: Double, fromCode: String, toCode: String) {
        try {
            val convertedAmount = CurrencyConverter.convert(amount, fromCode, toCode)
            val formattedResult = CurrencyConverter.formatCurrency(convertedAmount, toCode)
            val originalFormatted = CurrencyConverter.formatCurrency(amount, fromCode)
            
            _conversionResult.value = "$originalFormatted = $formattedResult"
            
        } catch (e: Exception) {
            _errorMessage.value = "Erro na conversão: ${e.message}"
        }
    }
    
    fun getCurrencyNames(): List<String> {
        return CurrencyRepository.getCurrencyNames()
    }
    
    fun getCurrencyCodes(): List<String> {
        return CurrencyRepository.getCurrencyCodes()
    }
}
