package com.example.validationapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val username = findViewById<EditText>(R.id.etUsername)
        val id = findViewById<EditText>(R.id.etId)
        val validate = findViewById<Button>(R.id.btnValidate)

        validate.setOnClickListener {

            val nameText = username.text.toString()
            val idText = id.text.toString()

            // Check empty fields
            if (nameText.isEmpty() || idText.isEmpty()) {
                Toast.makeText(this, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
            }

            // Check alphabets
            else if (!nameText.matches(Regex("^[a-zA-Z]+$"))) {
                Toast.makeText(this, "Username must contain alphabets only", Toast.LENGTH_SHORT).show()
            }

            // Check 4 digit ID
            else if (!idText.matches(Regex("^\\d{4}$"))) {
                Toast.makeText(this, "ID must be 4 digits", Toast.LENGTH_SHORT).show()
            }

            else {
                Toast.makeText(this, "Validation Successful", Toast.LENGTH_SHORT).show()
            }
        }
    }
}