package com.example.evaluacinpractica

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val nombre = intent.getStringExtra("nombre")

        val tvCardTitle = findViewById<TextView>(R.id.tvCardTitle)
        tvCardTitle.text = "Hola, $nombre!"

        val btnInicio = findViewById<Button>(R.id.btnInicio)
        btnInicio.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val btnCuvalles = findViewById<Button>(R.id.btnCuvalles)
        btnCuvalles.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.cuvalles.udg.mx"))
            startActivity(intent)
        }
    }
}

