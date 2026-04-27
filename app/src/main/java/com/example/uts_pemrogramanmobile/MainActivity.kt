package com.example.uts_pemrogramanmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnLatihan = findViewById<Button>(R.id.btnLatihan)
        btnLatihan.setOnClickListener {
            val intent = Intent(this, LatihanActivity::class.java)
            startActivity(intent)
        }
    }
}