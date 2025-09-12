package com.example.myfirstapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class Class_03_MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_class03_main)

        val edTxt_op1: EditText = findViewById(R.id.edTxt_op1)
        val edTxt_op2: EditText = findViewById(R.id.edTxt_op2)
        val txtVw_info: TextView = findViewById(R.id.txtVw_info)
        val spinner: Spinner = findViewById(R.id.spinner)
        val calcular_button: Button = findViewById(R.id.calcular_button)

        val opcionesSpinner = arrayOf(
            "Sumar"
            ,"Restar"
            ,"Multiplicar"
            ,"Hola Mundo"
            ,"Dividir"
        )

        // Adaptador de Array
        val adaptador = ArrayAdapter(this
            , android.R.layout.simple_spinner_item // Elementos listview
            , opcionesSpinner) // Objeto Spinner)

        // Mensaje Popup que muestra el resultado cuando se realiza la operación
        val toast = Toast.makeText(this, "mensaje", Toast.LENGTH_SHORT)
        toast.show()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}