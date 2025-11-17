package com.example.reserved

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.reserved.database.UserDAO // Importa tu DAO

class LoginActivity : AppCompatActivity() {

    private lateinit var userDAO: UserDAO // Declaración de la instancia del DAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Inicializa el UserDAO
        userDAO = UserDAO(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val btnContinueWithoutAccount = findViewById<Button>(R.id.btnContinueWithoutAccount)
        val btnCreateAccount = findViewById<Button>(R.id.btnCreateAccount)

        // Botón Login (VERIFICACIÓN IMPLEMENTADA AQUÍ)
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {

                // 1. Llamamos al método de verificación del DAO
                val userId = userDAO.getUserForLogin(email, password)

                if (userId > 0) {
                    // 2. Credenciales CORRECTAS: Inicia sesión
                    Toast.makeText(this, "Bienvenido! Iniciando sesión...", Toast.LENGTH_SHORT).show()
                    irAReserva()
                } else {
                    // 3. Credenciales INCORRECTAS
                    Toast.makeText(this, "Error: Email o contraseña incorrectos.", Toast.LENGTH_LONG).show()
                }
            } else {
                Toast.makeText(this, "Completa los campos de Email y Contraseña.", Toast.LENGTH_SHORT).show()
            }
        }

        // Botón Continuar sin Cuenta (VA DIRECTO A RESERVA)
        btnContinueWithoutAccount.setOnClickListener {
            irAReserva()
        }

        // Botón Crear Cuenta
        btnCreateAccount.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }

    private fun irAReserva() {
        val intent = Intent(this, HotelBookingActivity::class.java)
        // Puedes pasar el ID del usuario aquí si quieres personalizar la experiencia:
        // intent.putExtra("USER_ID", userId)
        startActivity(intent)
        finish() // Cierra la pantalla de login para que no se pueda volver atrás
    }
}