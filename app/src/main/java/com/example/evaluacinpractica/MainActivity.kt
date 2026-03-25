package com.example.evaluacinpractica

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etnombre = findViewById<EditText>(R.id.etnombre)
        val btnaceptar = findViewById<Button>(R.id.btaceptar)

        btnaceptar.setOnClickListener {
            val nombre = etnombre.text.toString()
            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("nombre", nombre)
            startActivity(intent)
        }
    }
}

