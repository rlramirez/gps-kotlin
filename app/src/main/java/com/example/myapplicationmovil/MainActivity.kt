package com.example.myapplicationmovil

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        ventana2()
        ventanaGPS()
        imagenes()
    }
    fun ventana2(){
        val btn_ventana2=findViewById<Button>(R.id.btn_ventana1)
        btn_ventana2.setOnClickListener() {
            val irVentana2= Intent(this, Ventana2::class.java)
            startActivity(irVentana2)
        }
    }
    fun ventanaGPS(){
        val btn_gps = findViewById<Button>(R.id.btn_gps)
        btn_gps.setOnClickListener() {
            val irVentanaGPS = Intent(this, InfoGPS::class.java)
            startActivity(irVentanaGPS)
        }
    }
    fun imagenes(){
        val btn_imagenes = findViewById<Button>(R.id.btn_imagenes)
        btn_imagenes.setOnClickListener() {
            val info = "Bienvenido a la app de android"
            //comentario de la linea de codigo
            Toast.makeText(this, info, Toast.LENGTH_LONG).show()
        }
    }
}