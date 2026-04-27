package com.example.uts_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Memastikan layout yang dipanggil benar
        setContentView(R.layout.activity_splash)

        // Menggunakan Handler untuk transisi halaman
        Handler(Looper.getMainLooper()).postDelayed({
            // Berpindah dari SplashActivity ke MainActivity
            val intent = Intent(this@SplashActivity, LoginActivity::class.java)
            startActivity(intent)

            // Menghapus SplashActivity dari stack agar tidak bisa di-back
            finish()
        }, 3000) // 3000ms = 3 detik
    }
}