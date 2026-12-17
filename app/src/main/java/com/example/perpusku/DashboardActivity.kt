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

        val username = intent.getStringExtra("USERNAME") ?: "Pengguna"
        val status = intent.getStringExtra("STATUS") ?: "User"

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvStatus = findViewById<TextView>(R.id.tvStatusDashboard)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        val menuBeranda = findViewById<LinearLayout>(R.id.menuBeranda)
        val menuBuku = findViewById<LinearLayout>(R.id.menuBuku)
        val menuProfil = findViewById<LinearLayout>(R.id.menuProfil)
        val contentDashboard = findViewById<View>(R.id.contentDashboard)
        val fragmentContainer = findViewById<View>(R.id.fragmentContainer)


        tvNama.text = username
        tvStatus.text = status

        // Tampilkan Beranda saat Dashboard dibuka
        contentDashboard.visibility = View.VISIBLE
        fragmentContainer.visibility = View.GONE
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, BerandaFragment())
            .commit()

        menuBeranda.setOnClickListener {
            contentDashboard.visibility = View.VISIBLE
            fragmentContainer.visibility = View.GONE
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, BerandaFragment())
                .commit()
        }

        menuBuku.setOnClickListener {
            contentDashboard.visibility = View.GONE
            fragmentContainer.visibility = View.VISIBLE
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, BukuFragment())
                .commit()
        }

        menuProfil.setOnClickListener {
            contentDashboard.visibility = View.GONE
            fragmentContainer.visibility = View.VISIBLE
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, ProfilFragment())
                .commit()
        }

        btnLogout.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}