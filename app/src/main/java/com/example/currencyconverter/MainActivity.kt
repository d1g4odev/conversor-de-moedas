package com.example.currencyconverter

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.currencyconverter.databinding.ActivityMainBinding
import com.example.currencyconverter.viewmodel.CurrencyViewModel

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: CurrencyViewModel
    private var fromCurrencyCode = "USD"
    private var toCurrencyCode = "BRL"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        viewModel = ViewModelProvider(this)[CurrencyViewModel::class.java]
        
        setupSpinners()
        setupClickListeners()
        observeViewModel()
    }
    
    private fun setupSpinners() {
        val currencyNames = viewModel.getCurrencyNames()
        val currencyCodes = viewModel.getCurrencyCodes()
        
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            currencyNames
        ).apply {
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }
        
        binding.fromCurrencySpinner.adapter = adapter
        binding.toCurrencySpinner.adapter = adapter
        
        binding.fromCurrencySpinner.setSelection(0) // USD
        binding.toCurrencySpinner.setSelection(2) // BRL
        
        binding.fromCurrencySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                fromCurrencyCode = currencyCodes[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        
        binding.toCurrencySpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                toCurrencyCode = currencyCodes[position]
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }
    
    private fun setupClickListeners() {
        binding.convertButton.setOnClickListener {
            performConversion()
        }
    }
    
    private fun observeViewModel() {
        viewModel.conversionResult.observe(this) { result ->
            binding.resultText.text = result
            binding.resultCard.visibility = View.VISIBLE
        }
        
        viewModel.errorMessage.observe(this) { error ->
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun performConversion() {
        val amountText = binding.amountEditText.text.toString().trim()
        
        if (amountText.isEmpty()) {
            Toast.makeText(this, "Digite um valor para converter", Toast.LENGTH_SHORT).show()
            return
        }
        
        try {
            val amount = amountText.toDouble()
            
            if (amount <= 0) {
                Toast.makeText(this, "Digite um valor maior que zero", Toast.LENGTH_SHORT).show()
                return
            }
            
            viewModel.convertCurrency(amount, fromCurrencyCode, toCurrencyCode)
            
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Digite um valor válido", Toast.LENGTH_SHORT).show()
        }
    }
}
