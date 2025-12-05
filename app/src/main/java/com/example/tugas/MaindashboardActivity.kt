package com.example.tugas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MaindashboardActivity : AppCompatActivity() {

    private lateinit var cardHome: MaterialCardView
    private lateinit var cardHelpdesk: MaterialCardView
    private lateinit var cardPegawai: MaterialCardView
    private lateinit var cardGaleri: MaterialCardView
    private lateinit var cardSurvey: MaterialCardView
    private lateinit var cardExit: MaterialCardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maindashboard)

        // Initialize views
        initViews()

        // Setup click listeners
        setupClickListeners()

        // 🔥 New Back Press Handler (Android 13+)
        onBackPressedDispatcher.addCallback(this) {
            showExitDialog()
        }
    }

    private fun initViews() {
        cardHome = findViewById(R.id.cardFormulir)
        cardHelpdesk = findViewById(R.id.cardFood)
        cardPegawai = findViewById(R.id.cardKalkulator)
        cardGaleri = findViewById(R.id.cardKonversisuhu)
        cardSurvey = findViewById(R.id.cardProfile)
        cardExit = findViewById(R.id.cardExit)
    }

    private fun setupClickListeners() {

        // Home
        cardHome.setOnClickListener {
            startActivity(Intent(this, FormulirMainActivity::class.java))
            Toast.makeText(this, "Membuka Home", Toast.LENGTH_SHORT).show()
        }

        // Helpdesk - Buka WhatsApp
        cardHelpdesk.setOnClickListener {
            startActivity(Intent(this, MainTransaksiActivity::class.java))
        }

        // Pegawai
        cardPegawai.setOnClickListener {
            startActivity(Intent(this, Kalkulator::class.java))
            Toast.makeText(this, "Membuka Data Pegawai", Toast.LENGTH_SHORT).show()
        }

        // Galeri
        cardGaleri.setOnClickListener {
            startActivity(Intent(this, MainKonversiSuhuActivity::class.java))
            Toast.makeText(this, "Membuka Galeri", Toast.LENGTH_SHORT).show()
        }

        // Survey
        cardSurvey.setOnClickListener {
            startActivity(Intent(this, MainprofilActivity::class.java))
            Toast.makeText(this, "Membuka Survey", Toast.LENGTH_SHORT).show()
        }

        // Exit
        cardExit.setOnClickListener {
            showExitDialog()
        }
    }

    private fun openWhatsApp() {
        try {
            val phoneNumber = "+6281234567890"
            val message = "Halo, saya memerlukan bantuan"

            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://wa.me/$phoneNumber?text=${Uri.encode(message)}")
            startActivity(intent)

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "WhatsApp tidak terinstal",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun showExitDialog() {
        AlertDialog.Builder(this)
            .setTitle("Keluar Aplikasi")
            .setMessage("Apakah Anda yakin ingin keluar dari aplikasi?")
            .setPositiveButton("Ya") { _, _ ->
                finishAffinity()
            }
            .setNegativeButton("Tidak", null)
            .setIcon(android.R.drawable.ic_dialog_alert)
            .show()
    }
}
