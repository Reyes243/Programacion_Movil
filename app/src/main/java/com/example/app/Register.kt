package com.example.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputLayout

class Register : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        btnBack.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        val tilFullName = findViewById<TextInputLayout>(R.id.tilFullName)
        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPhone = findViewById<TextInputLayout>(R.id.tilPhone)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val tilConfirmPassword = findViewById<TextInputLayout>(R.id.tilConfirmPassword)
        val btnRegisterSubmit = findViewById<Button>(R.id.btnRegisterSubmit)

        // Desactivar botón inicialmente
        btnRegisterSubmit.isEnabled = false

        val textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateForm(
                    tilFullName, tilEmail, tilPhone, tilPassword, tilConfirmPassword, btnRegisterSubmit
                )
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        tilFullName.editText?.addTextChangedListener(textWatcher)
        tilEmail.editText?.addTextChangedListener(textWatcher)
        tilPhone.editText?.addTextChangedListener(textWatcher)
        tilPassword.editText?.addTextChangedListener(textWatcher)
        tilConfirmPassword.editText?.addTextChangedListener(textWatcher)

        btnRegisterSubmit.setOnClickListener {
            val email = tilEmail.editText?.text.toString().trim()
            val password = tilPassword.editText?.text.toString().trim()
            val fullName = tilFullName.editText?.text.toString().trim()

            val sharedPref = getSharedPreferences("UserPrefs", Context.MODE_PRIVATE)
            val editor = sharedPref.edit()
            editor.putString(email, password)
            editor.putString("${email}_name", fullName)
            editor.apply()

            Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun validateForm(
        tilName: TextInputLayout,
        tilEmail: TextInputLayout,
        tilPhone: TextInputLayout,
        tilPass: TextInputLayout,
        tilConfirm: TextInputLayout,
        btn: Button
    ) {
        val name = tilName.editText?.text.toString().trim()
        val email = tilEmail.editText?.text.toString().trim()
        val phone = tilPhone.editText?.text.toString().trim()
        val pass = tilPass.editText?.text.toString().trim()
        val confirm = tilConfirm.editText?.text.toString().trim()

        var isFormValid = true

        // Validar Nombre (solo letras y espacios)
        if (name.isEmpty()) {
            isFormValid = false
        } else if (!name.matches(Regex("^[a-zA-Z\\s]+$"))) {
            tilName.error = getString(R.string.error_invalid_name)
            isFormValid = false
        } else {
            tilName.error = null
        }

        // Validar Email
        if (email.isEmpty()) {
            isFormValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = getString(R.string.error_invalid_email)
            isFormValid = false
        } else {
            tilEmail.error = null
        }

        // Validar Teléfono (10 dígitos exactos)
        if (phone.isEmpty()) {
            isFormValid = false
        } else if (!phone.matches(Regex("^\\d{10}$"))) {
            tilPhone.error = getString(R.string.error_invalid_phone)
            isFormValid = false
        } else {
            tilPhone.error = null
        }

        // Validar Password (mínimo 6)
        if (pass.isEmpty() || pass.length < 6) {
            isFormValid = false
        }

        // Validar Confirmación
        if (confirm != pass) {
            tilConfirm.error = getString(R.string.error_password_mismatch)
            isFormValid = false
        } else {
            tilConfirm.error = null
        }

        btn.isEnabled = isFormValid
    }
}
