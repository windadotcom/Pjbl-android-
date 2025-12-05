package com.example.tugas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainprofilActivity : AppCompatActivity() {

    // View components
    private lateinit var tvName: TextView
    private lateinit var tvUsername: TextView
    private lateinit var tvBio: TextView

    private lateinit var tvEmail: TextView
    private lateinit var tvPhone: TextView
    private lateinit var tvLocation: TextView
    private lateinit var tvWebsite: TextView

    private lateinit var btnEditProfile: MaterialButton
    private lateinit var btnShare: MaterialButton

    private lateinit var layoutEmail: LinearLayout
    private lateinit var layoutPhone: LinearLayout
    private lateinit var layoutLocation: LinearLayout

    private lateinit var ivProfile: ImageView
    private lateinit var ivCover: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mainprofil)

        // =======================
        // FIND VIEW BY ID
        // =======================
        tvName = findViewById(R.id.tvName)
        tvUsername = findViewById(R.id.tvUsername)
        tvBio = findViewById(R.id.tvBio)

        tvEmail = findViewById(R.id.tvEmail)
        tvPhone = findViewById(R.id.tvPhone)
        tvLocation = findViewById(R.id.tvLocation)
        tvWebsite = findViewById(R.id.tvWebsite)

        btnEditProfile = findViewById(R.id.btnEditProfile)
        btnShare = findViewById(R.id.btnShare)

        layoutEmail = findViewById(R.id.layoutEmail)
        layoutPhone = findViewById(R.id.layoutPhone)
        layoutLocation = findViewById(R.id.layoutLocation)

        ivProfile = findViewById(R.id.profil)
        ivCover = findViewById(R.id.ivCover)

        // =======================
        // BUTTON ACTIONS
        // =======================

        // Klik email → buka email app
        layoutEmail.setOnClickListener {
            val email = tvEmail.text.toString()
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$email")
            }
            startActivity(intent)
        }

        // Klik telepon → buka dial
        layoutPhone.setOnClickListener {
            val phone = tvPhone.text.toString().replace(" ", "")
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phone")
            }
            startActivity(intent)
        }

        // Klik lokasi → buka Google Maps
        layoutLocation.setOnClickListener {
            val location = tvLocation.text.toString()
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("geo:0,0?q=$location")
            }
            startActivity(intent)
        }

        // Klik website → buka browser
        tvWebsite.setOnClickListener {
            val website = tvWebsite.text.toString()
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("https://$website")
            }
            startActivity(intent)
        }

        // Tombol Edit Profile (contoh)
        btnEditProfile.setOnClickListener {
            // Kamu bisa pindah ke halaman edit, atau pop up dialog
            // Sementara aku buat toast saja
            android.widget.Toast.makeText(this, "Edit Profile diklik", android.widget.Toast.LENGTH_SHORT).show()
        }

        // Tombol Share → share profil kamu
        btnShare.setOnClickListener {
            val shareText =
                "Nama: ${tvName.text}\nUsername: ${tvUsername.text}\nWebsite: ${tvWebsite.text}"

            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(intent, "Bagikan Profil"))
        }
    }
}
