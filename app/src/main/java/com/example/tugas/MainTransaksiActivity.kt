package com.example.tugas

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.NumberFormat
import java.util.*

class MainTransaksiActivity : AppCompatActivity() {

    // Variabel untuk menyimpan jumlah pesanan
    private var jumlahMie = 0
    private var jumlahAyam = 0
    private var jumlahNasi = 0
    private var jumlahBakso = 0
    private var jumlahSoto = 0
    private var jumlahTeh = 0
    private var jumlahKopi = 0
    private var jumlahJus = 0

    // Harga per item
    private val hargaMie = 12000
    private val hargaAyam = 15000
    private val hargaNasi = 13000
    private val hargaBakso = 14000
    private val hargaSoto = 13000
    private val hargaTeh = 5000
    private val hargaKopi = 6000
    private val hargaJus = 7000

    // TextView untuk menampilkan total
    private lateinit var tvTotalHarga: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_maintransaksi)

        tvTotalHarga = findViewById(R.id.tvTotalHarga)

        setupMakanan()
        setupMinuman()
        setupButtonHitung()
    }

    private fun setupMakanan() {
        // === MIE GORENG ===
        val tvJumlahMie = findViewById<TextView>(R.id.tvJumlahMie)
        findViewById<Button>(R.id.btnMinusMie).setOnClickListener {
            if (jumlahMie > 0) {
                jumlahMie--
                tvJumlahMie.text = jumlahMie.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusMie).setOnClickListener {
            jumlahMie++
            tvJumlahMie.text = jumlahMie.toString()
            updateTotal()
        }

        // === AYAM GORENG ===
        val tvJumlahAyam = findViewById<TextView>(R.id.tvJumlahAyam)
        findViewById<Button>(R.id.btnMinusAyam).setOnClickListener {
            if (jumlahAyam > 0) {
                jumlahAyam--
                tvJumlahAyam.text = jumlahAyam.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusAyam).setOnClickListener {
            jumlahAyam++
            tvJumlahAyam.text = jumlahAyam.toString()
            updateTotal()
        }

        // === NASI GORENG ===
        val tvJumlahNasi = findViewById<TextView>(R.id.tvJumlahNasi)
        findViewById<Button>(R.id.btnMinusNasi).setOnClickListener {
            if (jumlahNasi > 0) {
                jumlahNasi--
                tvJumlahNasi.text = jumlahNasi.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusNasi).setOnClickListener {
            jumlahNasi++
            tvJumlahNasi.text = jumlahNasi.toString()
            updateTotal()
        }

        // === BAKSO ===
        val tvJumlahBakso = findViewById<TextView>(R.id.tvJumlahBakso)
        findViewById<Button>(R.id.btnMinusBakso).setOnClickListener {
            if (jumlahBakso > 0) {
                jumlahBakso--
                tvJumlahBakso.text = jumlahBakso.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusBakso).setOnClickListener {
            jumlahBakso++
            tvJumlahBakso.text = jumlahBakso.toString()
            updateTotal()
        }

        // === SOTO AYAM ===
        val tvJumlahSoto = findViewById<TextView>(R.id.tvJumlahSoto)
        findViewById<Button>(R.id.btnMinusSoto).setOnClickListener {
            if (jumlahSoto > 0) {
                jumlahSoto--
                tvJumlahSoto.text = jumlahSoto.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusSoto).setOnClickListener {
            jumlahSoto++
            tvJumlahSoto.text = jumlahSoto.toString()
            updateTotal()
        }
    }

    private fun setupMinuman() {
        // === ES TEH ===
        val tvJumlahTeh = findViewById<TextView>(R.id.tvJumlahTeh)
        findViewById<Button>(R.id.btnMinusTeh).setOnClickListener {
            if (jumlahTeh > 0) {
                jumlahTeh--
                tvJumlahTeh.text = jumlahTeh.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusTeh).setOnClickListener {
            jumlahTeh++
            tvJumlahTeh.text = jumlahTeh.toString()
            updateTotal()
        }

        // === KOPI HITAM ===
        val tvJumlahKopi = findViewById<TextView>(R.id.tvJumlahKopi)
        findViewById<Button>(R.id.btnMinusKopi).setOnClickListener {
            if (jumlahKopi > 0) {
                jumlahKopi--
                tvJumlahKopi.text = jumlahKopi.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusKopi).setOnClickListener {
            jumlahKopi++
            tvJumlahKopi.text = jumlahKopi.toString()
            updateTotal()
        }

        // === JUS JERUK ===
        val tvJumlahJus = findViewById<TextView>(R.id.tvJumlahJus)
        findViewById<Button>(R.id.btnMinusJus).setOnClickListener {
            if (jumlahJus > 0) {
                jumlahJus--
                tvJumlahJus.text = jumlahJus.toString()
                updateTotal()
            }
        }
        findViewById<Button>(R.id.btnPlusJus).setOnClickListener {
            jumlahJus++
            tvJumlahJus.text = jumlahJus.toString()
            updateTotal()
        }
    }

    private fun setupButtonHitung() {
        findViewById<Button>(R.id.btnHitung).setOnClickListener {
            val total = hitungTotal()
            val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))

            if (total > 0) {
                // Tampilkan detail pesanan
                val detail = buildString {
                    appendLine("DETAIL PESANAN:")
                    appendLine("─────────────────")
                    if (jumlahMie > 0) appendLine("Mie Goreng: $jumlahMie x ${formatter.format(hargaMie)}")
                    if (jumlahAyam > 0) appendLine("Ayam Goreng: $jumlahAyam x ${formatter.format(hargaAyam)}")
                    if (jumlahNasi > 0) appendLine("Nasi Goreng: $jumlahNasi x ${formatter.format(hargaNasi)}")
                    if (jumlahBakso > 0) appendLine("Bakso: $jumlahBakso x ${formatter.format(hargaBakso)}")
                    if (jumlahSoto > 0) appendLine("Soto Ayam: $jumlahSoto x ${formatter.format(hargaSoto)}")
                    if (jumlahTeh > 0) appendLine("Es Teh: $jumlahTeh x ${formatter.format(hargaTeh)}")
                    if (jumlahKopi > 0) appendLine("Kopi Hitam: $jumlahKopi x ${formatter.format(hargaKopi)}")
                    if (jumlahJus > 0) appendLine("Jus Jeruk: $jumlahJus x ${formatter.format(hargaJus)}")
                    appendLine("─────────────────")
                    append("TOTAL: ${formatter.format(total)}")
                }

                Toast.makeText(this, detail, Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this, "Belum ada pesanan!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun hitungTotal(): Int {
        return (jumlahMie * hargaMie) +
                (jumlahAyam * hargaAyam) +
                (jumlahNasi * hargaNasi) +
                (jumlahBakso * hargaBakso) +
                (jumlahSoto * hargaSoto) +
                (jumlahTeh * hargaTeh) +
                (jumlahKopi * hargaKopi) +
                (jumlahJus * hargaJus)
    }

    private fun updateTotal() {
        val total = hitungTotal()
        val formatter = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
        tvTotalHarga.text = "Total: ${formatter.format(total)}"
    }
}