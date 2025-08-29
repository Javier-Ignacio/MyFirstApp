package com.example.myfirstapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // val --> Variable no mutable

        val edUsername: EditText = findViewById(R.id.ed_username)
        val edPassword: EditText = findViewById(R.id.ed_password)
        val btnLogin: Button = findViewById(R.id.login_button)
        val txtMsj: TextView = findViewById(R.id.txt_msj)

        var defUsername = "uAdmin"
        var defPassword = "admin123"

        // Botón Login

        btnLogin.setOnClickListener {

            if(edUsername.text.toString() == defUsername.toString() && edPassword.text.toString() == defPassword.toString()){

                val nuevaVentana = Intent(this, MainActivity2::class.java)

                nuevaVentana.putExtra("par-usern", edUsername.text.toString())

                startActivity(nuevaVentana)
            }else{
                txtMsj.text = "ERROR Usuario/Password"
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}