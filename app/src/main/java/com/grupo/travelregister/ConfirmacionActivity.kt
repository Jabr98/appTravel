package com.grupo.travelregister

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class ConfirmacionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion)

        val txtDatos = findViewById<TextView>(R.id.txtDatos)
        val botonVolver = findViewById<Button>(R.id.btnVolver)
        val botonSalir = findViewById<Button>(R.id.btnSalir)

        val nombre = intent.getStringExtra("nombre")
        val destino = intent.getStringExtra("destino")
        val transporte = intent.getStringExtra("transporte")
        val servicios = intent.getStringExtra("servicios")

        txtDatos.text =
            "Nombre: $nombre\nDestino: $destino\nTransporte: $transporte\nServicios: $servicios"

        botonVolver.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        botonSalir.setOnClickListener {
            finishAffinity()
        }
    }
}