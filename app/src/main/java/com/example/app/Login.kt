package com.example.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val btnLoginSubmit = findViewById<Button>(R.id.btnLoginSubmit)

        btnLoginSubmit.setOnClickListener {
            val email = tilEmail.editText?.text.toString().trim()
            val password = tilPassword.editText?.text.toString().trim()

            var isValid = true

            // Validaciones básicas de formato
            if (email.isEmpty()) {
                tilEmail.error = getString(R.string.error_empty_field)
                isValid = false
            } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                tilEmail.error = getString(R.string.error_invalid_email)
                isValid = false
            } else {
                tilEmail.error = null
            }

            if (password.isEmpty()) {
                tilPassword.error = getString(R.string.error_empty_field)
                isValid = false
            } else {
                tilPassword.error = null
            }

            if (isValid) {
                // Verificar contra "mi data" (SharedPreferences)
                val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
                val savedPassword = sharedPref.getString(email, null)

                if (savedPassword == null) {
                    // El usuario no existe
                    tilEmail.error = getString(R.string.error_user_not_found)
                } else if (savedPassword != password) {
                    // Contraseña incorrecta
                    tilPassword.error = getString(R.string.error_wrong_password)
                } else {
                    // Todo correcto
                    val intent = Intent(this, Home::class.java)
                    startActivity(intent)
                    finishAffinity()
                }
            }
        }
    }
}
