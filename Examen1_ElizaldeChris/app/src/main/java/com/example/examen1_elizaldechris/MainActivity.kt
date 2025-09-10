package com.example.examen1_elizaldechris

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    var tipoAccion = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonTraducir: Button = findViewById(R.id.buttonTraducir)
        val buttonConvertir: Button = findViewById(R.id.buttonConvertir)
        val buttonConfirm: Button = findViewById(R.id.buttonConfirm)
        val txtDescriptivo: TextView = findViewById(R.id.txtDescriptivo)
        val editTextPalabra: EditText = findViewById(R.id.editTextPalabra)
        val txtResultado: TextView = findViewById(R.id.txtResultado)

        buttonTraducir.setOnClickListener{
            txtDescriptivo.text = "Palabra a traducir"
            buttonConfirm.visibility = View.VISIBLE
            buttonConfirm.text = "Tradúceme!"
            tipoAccion = "traduccion"
        }

        buttonConvertir.setOnClickListener{
            txtDescriptivo.text = "Palabra a convertir"
            buttonConfirm.visibility = View.VISIBLE
            buttonConfirm.text = "Conviérteme!"
            tipoAccion = "convertir"
        }

        buttonConfirm.setOnClickListener {
            val valorTexto = editTextPalabra.text.toString()

            if(valorTexto.isEmpty()){
                txtResultado.text = "El campo se encuentra vacio!"
                return @setOnClickListener
            }

            val resultado = when(tipoAccion){
            "traduccion" -> {
                for (){

                }
            }
        }


        }


    }


}