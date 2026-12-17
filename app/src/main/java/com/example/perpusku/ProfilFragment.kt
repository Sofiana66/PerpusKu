package com.example.perpusku

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProfilFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 32, 32, 32)
        }

        val judul = TextView(requireContext()).apply {
            text = "Profil PerpusKu"
            textSize = 24f
            setTextColor(0xFF405A83.toInt())
        }

        val informasi = TextView(requireContext()).apply {
            text = """
                Nama Aplikasi: PerpusKu

                Jenis Aplikasi:
                Informasi Perpustakaan

                Kategori:
                Buku Informatika dan Novel

                Tujuan:
                Memudahkan pengguna melihat
                koleksi buku perpustakaan.
            """.trimIndent()
            textSize = 16f
            setTextColor(0xFF333333.toInt())
            setPadding(0, 24, 0, 0)
        }

        layout.addView(judul)
        layout.addView(informasi)

        return layout
    }
}