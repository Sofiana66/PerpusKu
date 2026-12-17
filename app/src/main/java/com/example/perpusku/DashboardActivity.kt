package com.example.perpusku

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        // Mengambil data dari halaman Login
        val username = intent.getStringExtra("USERNAME") ?: "Pengguna"
        val status = intent.getStringExtra("STATUS") ?: "User"

        // Menghubungkan komponen XML
        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvStatus = findViewById<TextView>(R.id.tvStatusDashboard)
        val tvAkses = findViewById<TextView>(R.id.tvAkses)
        val tvInformasiAkses = findViewById<TextView>(R.id.tvInformasiAkses)

        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val cardPengaturan = findViewById<TextView>(R.id.cardPengaturan)
        val cardNotifikasi = findViewById<TextView>(R.id.cardNotifikasi)
        val cardTentang = findViewById<TextView>(R.id.cardTentang)

        val menuBeranda = findViewById<LinearLayout>(R.id.menuBeranda)
        val menuBuku = findViewById<LinearLayout>(R.id.menuBuku)
        val menuProfil = findViewById<LinearLayout>(R.id.menuProfil)

        val contentDashboard = findViewById<View>(R.id.contentDashboard)
        val fragmentContainer = findViewById<View>(R.id.fragmentContainer)

        // Menampilkan nama dan status pengguna
        tvNama.text = username
        tvStatus.text = status

        // Mengatur hak akses Admin dan User
        if (status == "Admin") {

            tvAkses.text = "Akses Penuh"
            tvAkses.setTextColor(0xFF2E7D32.toInt())
            tvAkses.setBackgroundColor(0xFFE8F5E9.toInt())

            tvInformasiAkses.text =
                "Anda memiliki akses penuh ke seluruh fitur PerpusKu."

            cardPengaturan.visibility = View.VISIBLE
            cardNotifikasi.visibility = View.VISIBLE
            cardTentang.visibility = View.VISIBLE

        } else {

            tvAkses.text = "Akses Terbatas"
            tvAkses.setTextColor(0xFFE65100.toInt())
            tvAkses.setBackgroundColor(0xFFFFF3E0.toInt())

            tvInformasiAkses.text =
                "Anda masuk sebagai User dan memiliki akses terbatas pada fitur PerpusKu."

            cardPengaturan.visibility = View.GONE
            cardNotifikasi.visibility = View.GONE
            cardTentang.visibility = View.GONE
        }

        // Tampilan awal Dashboard
        contentDashboard.visibility = View.VISIBLE
        fragmentContainer.visibility = View.GONE

        // Menu Beranda
        menuBeranda.setOnClickListener {
            contentDashboard.visibility = View.VISIBLE
            fragmentContainer.visibility = View.GONE
        }

        // Menu Buku
        menuBuku.setOnClickListener {
            contentDashboard.visibility = View.GONE
            fragmentContainer.visibility = View.VISIBLE

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, BukuFragment())
                .commit()
        }

        // Menu Profil
        menuProfil.setOnClickListener {
            contentDashboard.visibility = View.GONE
            fragmentContainer.visibility = View.VISIBLE

            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, ProfilFragment())
                .commit()
        }

        // Tombol Logout
        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}