package com.example.uts_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.widget.TextView // Ganti ke TextView jika di XML pakai TextView
import androidx.appcompat.app.AppCompatActivity

class LatihanActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_latihan)

        // Hubungkan ke ID yang ada di XML tadi
        val tvCekProtein = findViewById<TextView>(R.id.btnKalkulator)

        tvCekProtein.setOnClickListener {
            // PASTIKAN TUJUANNYA ADALAH KalkulatorProteinActivity
            // Jangan sampai tertulis MainActivity di sini
            val intent = Intent(this@LatihanActivity, KalkulatorProteinActivity::class.java)
            startActivity(intent)
        }
    }
}