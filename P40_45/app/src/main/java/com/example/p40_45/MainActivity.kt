package com.example.p40_45

import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Calculator
        val n1 = findViewById<EditText>(R.id.num1)
        val n2 = findViewById<EditText>(R.id.num2)
        val resultCalc = findViewById<TextView>(R.id.resultCalc)

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            if (n1.text.isNotEmpty() && n2.text.isNotEmpty()) {
                val res = n1.text.toString().toDouble() +
                        n2.text.toString().toDouble()
                resultCalc.text = "Result: $res"
            } else {
                resultCalc.text = "Please enter values"
            }
        }

        findViewById<Button>(R.id.btnSub).setOnClickListener {
            if (n1.text.isNotEmpty() && n2.text.isNotEmpty()) {
                val res = n1.text.toString().toDouble() -
                        n2.text.toString().toDouble()
                resultCalc.text = "Result: $res"
            } else {
                resultCalc.text = "Please enter values"
            }
        }

        findViewById<Button>(R.id.btnMul).setOnClickListener {
            if (n1.text.isNotEmpty() && n2.text.isNotEmpty()) {
                val res = n1.text.toString().toDouble() *
                        n2.text.toString().toDouble()
                resultCalc.text = "Result: $res"
            } else {
                resultCalc.text = "Please enter values"
            }
        }

        findViewById<Button>(R.id.btnDiv).setOnClickListener {
            if (n1.text.isNotEmpty() && n2.text.isNotEmpty()) {
                val divisor = n2.text.toString().toDouble()
                if (divisor != 0.0) {
                    val res = n1.text.toString().toDouble() / divisor
                    resultCalc.text = "Result: $res"
                } else {
                    resultCalc.text = "Cannot divide by zero"
                }
            } else {
                resultCalc.text = "Please enter values"
            }
        }

        val m1 = findViewById<EditText>(R.id.m1)
        val m2 = findViewById<EditText>(R.id.m2)
        val m3 = findViewById<EditText>(R.id.m3)
        val resultMarks = findViewById<TextView>(R.id.resultMarks)

        findViewById<Button>(R.id.btnMarks).setOnClickListener {
            if (m1.text.isNotEmpty() && m2.text.isNotEmpty() && m3.text.isNotEmpty()) {
                val total = m1.text.toString().toInt() +
                        m2.text.toString().toInt() +
                        m3.text.toString().toInt()
                val per = total / 3.0
                resultMarks.text = "Total: $total\nPercentage: $per"
            } else {
                resultMarks.text = "Enter all marks"
            }
        }


    }
}