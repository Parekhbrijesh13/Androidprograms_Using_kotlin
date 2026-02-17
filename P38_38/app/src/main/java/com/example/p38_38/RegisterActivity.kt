package com.example.p38_38

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.*
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val etName = findViewById<EditText>(R.id.etName)
        val rgGender = findViewById<RadioGroup>(R.id.rgGender)
        val etMobile = findViewById<EditText>(R.id.etMobile)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val cbReading = findViewById<CheckBox>(R.id.cbReading)
        val cbSports = findViewById<CheckBox>(R.id.cbSports)
        val cbMusic = findViewById<CheckBox>(R.id.cbMusic)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {

            val name = etName.text.toString()
            val mobile = etMobile.text.toString()
            val address = etAddress.text.toString()

            val genderId = rgGender.checkedRadioButtonId
            val gender = if (genderId != -1) {
                findViewById<RadioButton>(genderId).text.toString()
            } else {
                "Not Selected"
            }

            val hobbies = mutableListOf<String>()
            if (cbReading.isChecked) hobbies.add("Reading")
            if (cbSports.isChecked) hobbies.add("Sports")
            if (cbMusic.isChecked) hobbies.add("Music")

            val result = """
                Name: $name
                Gender: $gender
                Mobile: $mobile
                Address: $address
                Hobbies: ${hobbies.joinToString()}
            """.trimIndent()

            /*Log.d("REGISTER_DATA", result)*/
            Toast.makeText(this, result, Toast.LENGTH_LONG).show()
        }
    }
}