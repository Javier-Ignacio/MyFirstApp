package com.example.myfirstapp

import android.content.Intent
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

        val edTxt_nombre: EditText = findViewById(R.id.edTxt_nombre)
        val edTxt_contraseña: EditText = findViewById(R.id.edTxt_contraseña)
        val init_sesion_button: Button = findViewById(R.id.init_sesion_button)

        val userAdmin = "Admin"
        val adminPassword = "admin123"

        init_sesion_button.setOnClickListener {

            if(edTxt_nombre.text.toString() == userAdmin && edTxt_contraseña.text.toString() == adminPassword) {
                val nuevaVentana = Intent(this, Class_03_MainActivity2::class.java)
                startActivity(nuevaVentana)
                Toast.makeText(this,"Sesión Iniciada Correctamente", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this,"Usuario o Contraseña Incorrectos", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}