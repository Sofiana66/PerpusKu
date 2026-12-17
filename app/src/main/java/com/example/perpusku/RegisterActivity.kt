package com.example.perpusku

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val etUsername = findViewById<EditText>(R.id.etRegisterUsername)
        val etPassword = findViewById<EditText>(R.id.etRegisterPassword)
        val spStatus = findViewById<Spinner>(R.id.spRegisterStatus)
        val btnRegister = findViewById<Button>(R.id.btnRegister)
        val btnReset = findViewById<Button>(R.id.btnRegisterReset)
        val tvLogin = findViewById<TextView>(R.id.tvKembaliLogin)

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

        btnReset.setOnClickListener {
            etUsername.text.clear()
            etPassword.text.clear()
            spStatus.setSelection(0)
        }

        // Tombol Register tidak menjalankan proses pendaftaran.

        tvLogin.setOnClickListener {
            finish()
        }
    }
}