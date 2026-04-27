package com.example.uts_pemrogramanmobile

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class KalkulatorProteinActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kalkulator_protein)

        val etBerat = findViewById<EditText>(R.id.etBeratBadan)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnHitung.setOnClickListener {
            val beratStr = etBerat.text.toString()

            if (beratStr.isNotEmpty()) {
                try {
                    val beratInt = beratStr.toInt()
                    val hasil = beratInt * 2

                    tvHasil.text = "Target: ${hasil}g Protein"

                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Angka tidak valid", Toast.LENGTH_SHORT).show()
                }
            } else {
                etBerat.error = "Masukkan berat badan dulu!"
                Toast.makeText(this, "Berat badan kosong", Toast.LENGTH_SHORT).show()
            }
        }
    }
}