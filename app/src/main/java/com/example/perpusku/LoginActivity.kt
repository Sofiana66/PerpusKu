package com.example.perpusku

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val spStatus = findViewById<Spinner>(R.id.spStatus)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val tvDaftar = findViewById<TextView>(R.id.tvDaftar)

        // Pilihan status
        val daftarStatus = arrayOf("Pilih Status", "Admin", "User")

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            daftarStatus
        )
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        spStatus.adapter = adapter
        spStatus.setSelection(0)

        // Tombol Reset
        btnReset.setOnClickListener {
            etUsername.text.clear()
            etPassword.text.clear()
            spStatus.setSelection(0)
        }

        // Menu Register
        tvDaftar.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // Tombol Login
        btnLogin.setOnClickListener {

            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString()
            val status = spStatus.selectedItem.toString()

            if (username.isEmpty() || password.isEmpty() ||
                status == "Pilih Status"
            ) {
                Toast.makeText(
                    this,
                    "Lengkapi semua data!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val intent = Intent(this, DashboardActivity::class.java)
                intent.putExtra("USERNAME", username)
                intent.putExtra("STATUS", status)
                startActivity(intent)
            }
        }
    }
}