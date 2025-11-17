package com.example.reserved

import  android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.reserved.database.UserDAO // <-- Asegúrate de esta importación

class RegisterActivity : AppCompatActivity() {

    private lateinit var userDAO: UserDAO // 1. Declarar la instancia del DAO

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        userDAO = UserDAO(this) // 2. Inicializar la instancia del DAO

        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val name = etFullName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString()
            val confirmPass = etConfirmPassword.text.toString()

            if (name.isNotEmpty() && email.isNotEmpty() &&
                password.isNotEmpty() && password == confirmPass) {

                // 3. ¡CORRECCIÓN APLICADA AQUÍ!
                val newRowId = userDAO.insertUser(name, email, password)

                if (newRowId > 0) {
                    Toast.makeText(this, "Cuenta creada y guardada!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Error: El email ya está registrado.", Toast.LENGTH_LONG).show()
                }

            } else {
                Toast.makeText(this, "Verifica que las contraseñas coincidan y los campos no estén vacíos.", Toast.LENGTH_LONG).show()
            }
        }
    }
}