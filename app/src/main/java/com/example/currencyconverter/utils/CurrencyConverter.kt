package com.example.currencyconverter.utils

import com.example.currencyconverter.data.CurrencyRepository
import java.math.BigDecimal
import java.math.RoundingMode

object CurrencyConverter {
    
    fun convert(
        amount: Double,
        fromCurrencyCode: String,
        toCurrencyCode: String
    ): Double {
        val fromCurrency = CurrencyRepository.getCurrencyByCode(fromCurrencyCode)
        val toCurrency = CurrencyRepository.getCurrencyByCode(toCurrencyCode)
        
        if (fromCurrency == null || toCurrency == null) {
            throw IllegalArgumentException("Moeda não encontrada")
        }
        
        val amountInUSD = amount / fromCurrency.rateToUSD
        val convertedAmount = amountInUSD * toCurrency.rateToUSD
        
        return BigDecimal(convertedAmount)
            .setScale(2, RoundingMode.HALF_UP)
            .toDouble()
    }
    
    fun formatCurrency(amount: Double, currencyCode: String): String {
        return when (currencyCode) {
            "USD" -> "$%.2f".format(amount)
            "EUR" -> "€%.2f".format(amount)
            "BRL" -> "R$ %.2f".format(amount)
            "GBP" -> "£%.2f".format(amount)
            "JPY" -> "¥%.0f".format(amount)
            "CAD" -> "C$%.2f".format(amount)
            "AUD" -> "A$%.2f".format(amount)
            "CHF" -> "Fr %.2f".format(amount)
            else -> "%.2f %s".format(amount, currencyCode)
        }
    }
}
