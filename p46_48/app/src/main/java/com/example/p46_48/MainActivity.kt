package com.example.p46_48

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import android.widget.*
import android.graphics.Typeface
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // (46) CheckBox Sum
        val cb400 = findViewById<CheckBox>(R.id.cb400)
        val cb700 = findViewById<CheckBox>(R.id.cb700)
        val cb900 = findViewById<CheckBox>(R.id.cb900)
        val btnTotal = findViewById<Button>(R.id.btnTotal)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        btnTotal.setOnClickListener {
            var total = 0

            if (cb400.isChecked) total += 400
            if (cb700.isChecked) total += 700
            if (cb900.isChecked) total += 900

            txtTotal.text = "Total: $total"
        }

        // (47) Bold / Italic
        val cbBold = findViewById<CheckBox>(R.id.cbBold)
        val cbItalic = findViewById<CheckBox>(R.id.cbItalic)
        val txtUniversity = findViewById<TextView>(R.id.txtUniversity)

        fun applyStyle() {
            when {
                cbBold.isChecked && cbItalic.isChecked ->
                    txtUniversity.setTypeface(null, Typeface.BOLD_ITALIC)

                cbBold.isChecked ->
                    txtUniversity.setTypeface(null, Typeface.BOLD)

                cbItalic.isChecked ->
                    txtUniversity.setTypeface(null, Typeface.ITALIC)

                else ->
                    txtUniversity.setTypeface(null, Typeface.NORMAL)
            }
        }

        cbBold.setOnClickListener { applyStyle() }
        cbItalic.setOnClickListener { applyStyle() }


    }
}