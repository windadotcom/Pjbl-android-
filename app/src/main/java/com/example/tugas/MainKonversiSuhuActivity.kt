package com.example.tugas

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import java.text.DecimalFormat

class MainKonversiSuhuActivity : AppCompatActivity() {

    private lateinit var etInput: TextInputEditText
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var btnConvert: MaterialButton
    private lateinit var tvResult: TextView
    private lateinit var tvFormula: TextView

    private val df = DecimalFormat("#.##")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_mainkonversisuhu)

        // Initialize views
        initViews()

        // Setup Spinners
        setupSpinners()

        // Handle button click
        btnConvert.setOnClickListener {
            convertTemperature()
        }
    }

    private fun initViews() {
        etInput = findViewById(R.id.etInput)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        btnConvert = findViewById(R.id.btnConvert)
        tvResult = findViewById(R.id.tvResult)
        tvFormula = findViewById(R.id.tvFormula)
    }

    private fun setupSpinners() {
        val tempUnits = arrayOf("Celsius (°C)", "Fahrenheit (°F)", "Kelvin (K)")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            tempUnits
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        spinnerTo.setSelection(1) // default target = Fahrenheit
    }

    private fun convertTemperature() {
        val inputStr = etInput.text.toString().trim()

        if (inputStr.isEmpty()) {
            Toast.makeText(this, "Masukkan nilai suhu!", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val inputValue = inputStr.toDouble()
            val fromUnit = spinnerFrom.selectedItem.toString()
            val toUnit = spinnerTo.selectedItem.toString()

            // If same unit → no conversion
            if (fromUnit == toUnit) {
                tvResult.text = "${df.format(inputValue)} ${getUnitSymbol(toUnit)}"
                tvFormula.text = "Tidak ada konversi (satuan sama)"
                return
            }

            // Convert to Celsius first
            val celsius = toCelsius(inputValue, fromUnit)

            // Convert Celsius → target
            val result = fromCelsius(celsius, toUnit)

            // Display result
            tvResult.text = "${df.format(result)} ${getUnitSymbol(toUnit)}"

            // Display formula used
            tvFormula.text = getConversionFormula(fromUnit, toUnit)

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Input tidak valid!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun toCelsius(value: Double, fromUnit: String): Double {
        return when (fromUnit) {
            "Celsius (°C)" -> value
            "Fahrenheit (°F)" -> (value - 32) * 5.0 / 9.0
            "Kelvin (K)" -> value - 273.15
            else -> value
        }
    }

    private fun fromCelsius(celsius: Double, toUnit: String): Double {
        return when (toUnit) {
            "Celsius (°C)" -> celsius
            "Fahrenheit (°F)" -> (celsius * 9.0 / 5.0) + 32
            "Kelvin (K)" -> celsius + 273.15
            else -> celsius
        }
    }

    private fun getUnitSymbol(unit: String): String {
        return when (unit) {
            "Celsius (°C)" -> "°C"
            "Fahrenheit (°F)" -> "°F"
            "Kelvin (K)" -> "K"
            else -> ""
        }
    }

    private fun getConversionFormula(from: String, to: String): String {
        return when {
            from == "Celsius (°C)" && to == "Fahrenheit (°F)" ->
                "°F = (°C × 9/5) + 32"

            from == "Celsius (°C)" && to == "Kelvin (K)" ->
                "K = °C + 273.15"

            from == "Fahrenheit (°F)" && to == "Celsius (°C)" ->
                "°C = (°F - 32) × 5/9"

            from == "Fahrenheit (°F)" && to == "Kelvin (K)" ->
                "K = (°F - 32) × 5/9 + 273.15"

            from == "Kelvin (K)" && to == "Celsius (°C)" ->
                "°C = K - 273.15"

            from == "Kelvin (K)" && to == "Fahrenheit (°F)" ->
                "°F = (K - 273.15) × 9/5 + 32"

            else -> ""
        }
    }
}
