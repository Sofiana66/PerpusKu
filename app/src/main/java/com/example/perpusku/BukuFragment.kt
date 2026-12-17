package com.example.perpusku

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment

class BukuFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val layout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(30, 32, 32, 32)
        }

        val judul = TextView(requireContext()).apply {
            text = "Koleksi Buku PerpusKu"
            textSize = 17f
            setTextColor(0xff9c27B0.toInt())
            setPadding(0, 0, 0, 20)
        }

        layout.addView(judul)

        val kategoriInformatika = TextView(requireContext()).apply {
            text = "BUKU INFORMATIKA"
            textSize = 13f
            setTextColor(0xff9c27B0.toInt())
            setPadding(0, 16, 0, 12)
        }

        layout.addView(kategoriInformatika)

        val bukuInformatika = listOf(
            "1. Dasar-Dasar Pemrograman",
            "2. Algoritma dan Struktur Data",
            "3. Pemrograman Android dengan Kotlin",
            "4. Basis Data dan SQL",
            "5. Jaringan Komputer",
            "6. Keamanan Siber",
            "7. Kecerdasan Buatan",
            "8. Machine Learning",
            "9. Rekayasa Perangkat Lunak",
            "10. Sistem Operasi"
        )

        for (buku in bukuInformatika) {
            tambahBuku(layout, buku)
        }

        val kategoriNovel = TextView(requireContext()).apply {
            text = "KOLEKSI NOVEL"
            textSize = 13f
            setTextColor(0xFF405A83.toInt())
            setPadding(0, 24, 0, 12)
        }

        layout.addView(kategoriNovel)

        val novel = listOf(
            "1. Sang pemimpi  - Andrea Hirata",
            "2. Hujan - Tere Liye",

        )

        for (buku in novel) {
            tambahBuku(layout, buku)
        }

        return layout
    }

    private fun tambahBuku(layout: LinearLayout, namaBuku: String) {
        val item = TextView(requireContext()).apply {
            text = namaBuku
            textSize = 14f
            setTextColor(0xFF333333.toInt())
            setPadding(0, 12, 0, 12)
        }

        layout.addView(item)
    }
}