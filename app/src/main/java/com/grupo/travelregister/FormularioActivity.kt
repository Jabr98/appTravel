package com.grupo.travelregister

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class FormularioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val nombre = findViewById<EditText>(R.id.etNombre)
        val destino = findViewById<EditText>(R.id.etDestino)
        val radioGrupo = findViewById<RadioGroup>(R.id.radioGrupo)

        val checkHotel = findViewById<CheckBox>(R.id.checkHotel)
        val checkGuia = findViewById<CheckBox>(R.id.checkGuia)
        val checkNinguno = findViewById<CheckBox>(R.id.checkNinguno)

        val boton = findViewById<Button>(R.id.btnEnviar)

        boton.setOnClickListener {

            val nombreTexto = nombre.text.toString()
            val destinoTexto = destino.text.toString()

            // VALIDACIONES
            if (nombreTexto.isEmpty()) {
                nombre.error = "Ingrese su nombre"
                return@setOnClickListener
            }

            if (destinoTexto.isEmpty()) {
                destino.error = "Ingrese un destino"
                return@setOnClickListener
            }

            if (radioGrupo.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Seleccione un transporte", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!checkHotel.isChecked && !checkGuia.isChecked && !checkNinguno.isChecked) {
                Toast.makeText(this, "Seleccione al menos un servicio adicional", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val transporteId = radioGrupo.checkedRadioButtonId
            val transporte = findViewById<RadioButton>(transporteId).text.toString()

            val servicios = when {
                checkNinguno.isChecked -> "Ninguno"
                else -> {
                    val hotel = if (checkHotel.isChecked) "Hotel " else ""
                    val guia = if (checkGuia.isChecked) "Guía " else ""
                    hotel + guia
                }
            }

            val intent = Intent(this, ConfirmacionActivity::class.java)

            intent.putExtra("nombre", nombreTexto)
            intent.putExtra("destino", destinoTexto)
            intent.putExtra("transporte", transporte)
            intent.putExtra("servicios", servicios)

            startActivity(intent)
        }
    }
}