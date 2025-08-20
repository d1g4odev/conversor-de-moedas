package com.example.currencyconverter.data

object CurrencyRepository {
    
    private val currencies = listOf(
        Currency("USD", "Dólar Americano", 1.0),
        Currency("EUR", "Euro", 0.85),
        Currency("BRL", "Real Brasileiro", 5.10),
        Currency("GBP", "Libra Esterlina", 0.73),
        Currency("JPY", "Iene Japonês", 149.50),
        Currency("CAD", "Dólar Canadense", 1.35),
        Currency("AUD", "Dólar Australiano", 1.52),
        Currency("CHF", "Franco Suíço", 0.88)
    )
    
    fun getAllCurrencies(): List<Currency> = currencies
    
    fun getCurrencyByCode(code: String): Currency? {
        return currencies.find { it.code == code }
    }
    
    fun getCurrencyNames(): List<String> {
        return currencies.map { "${it.code} - ${it.name}" }
    }
    
    fun getCurrencyCodes(): List<String> {
        return currencies.map { it.code }
    }
}
