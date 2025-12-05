package com.example.tugas

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class FormulirMainActivity : AppCompatActivity() {

    private lateinit var etNama: TextInputEditText
    private lateinit var etAlamat: TextInputEditText
    private lateinit var etNoHP: TextInputEditText
    private lateinit var spinnerAgama: Spinner
    private lateinit var cbOlahraga: CheckBox
    private lateinit var cbMembaca: CheckBox
    private lateinit var cbMenulis: CheckBox
    private lateinit var cbGaming: CheckBox
    private lateinit var btnSubmit: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.formulir_main)

        // Initialize views
        initViews()

        // Setup Spinner
        setupSpinner()

        // Handle button click
        btnSubmit.setOnClickListener {
            submitForm()
        }
    }

    private fun initViews() {
        etNama = findViewById(R.id.etNama)
        etAlamat = findViewById(R.id.etAlamat)
        etNoHP = findViewById(R.id.etNoHP)
        spinnerAgama = findViewById(R.id.spinnerAgama)
        cbOlahraga = findViewById(R.id.cbOlahraga)
        cbMembaca = findViewById(R.id.cbMembaca)
        cbMenulis = findViewById(R.id.cbMenulis)
        cbGaming = findViewById(R.id.cbGaming)
        btnSubmit = findViewById(R.id.btnSubmit)
    }

    private fun setupSpinner() {
        val agamaList = arrayOf(
            "Pilih Agama",
            "Islam",
            "Kristen",
            "Katolik",
            "Hindu",
            "Buddha",
            "Konghucu"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            agamaList
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerAgama.adapter = adapter
    }

    private fun submitForm() {
        val nama = etNama.text.toString().trim()
        val alamat = etAlamat.text.toString().trim()
        val noHP = etNoHP.text.toString().trim()
        val agama = spinnerAgama.selectedItem.toString()

        // Validation
        if (nama.isEmpty()) {
            Toast.makeText(this, "Nama harus diisi!", Toast.LENGTH_SHORT).show()
            etNama.requestFocus()
            return
        }

        if (alamat.isEmpty()) {
            Toast.makeText(this, "Alamat harus diisi!", Toast.LENGTH_SHORT).show()
            etAlamat.requestFocus()
            return
        }

        if (noHP.isEmpty()) {
            Toast.makeText(this, "Nomor HP harus diisi!", Toast.LENGTH_SHORT).show()
            etNoHP.requestFocus()
            return
        }

        if (agama == "Pilih Agama") {
            Toast.makeText(this, "Silakan pilih agama!", Toast.LENGTH_SHORT).show()
            return
        }

        // Collect hobbies
        val hobiList = mutableListOf<String>()
        if (cbOlahraga.isChecked) hobiList.add("Olahraga")
        if (cbMembaca.isChecked) hobiList.add("Membaca")
        if (cbMenulis.isChecked) hobiList.add("Menulis")
        if (cbGaming.isChecked) hobiList.add("Gaming")

        val hobi = if (hobiList.isEmpty()) "Tidak ada" else hobiList.joinToString(", ")

        // Display result
        val hasil = """
            Pendaftaran Berhasil!
            
            Nama: $nama
            Alamat: $alamat
            No HP: $noHP
            Agama: $agama
            Hobi: $hobi
        """.trimIndent()

        Toast.makeText(this, hasil, Toast.LENGTH_LONG).show()

        // Clear form
        clearForm()
    }

    private fun clearForm() {
        etNama.text?.clear()
        etAlamat.text?.clear()
        etNoHP.text?.clear()
        spinnerAgama.setSelection(0)
        cbOlahraga.isChecked = false
        cbMembaca.isChecked = false
        cbMenulis.isChecked = false
        cbGaming.isChecked = false
    }

    // Optional: Method untuk toggle dark mode
    fun toggleDarkMode(isDarkMode: Boolean) {
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
}