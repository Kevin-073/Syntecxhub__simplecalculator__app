package com.example.simplecalculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView

    private var firstNumber = ""
    private var secondNumber = ""
    private var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        display = findViewById(R.id.txtDisplay)

        setupNumberButton(R.id.btn0, "0")
        setupNumberButton(R.id.btn1, "1")
        setupNumberButton(R.id.btn2, "2")
        setupNumberButton(R.id.btn3, "3")
        setupNumberButton(R.id.btn4, "4")
        setupNumberButton(R.id.btn5, "5")
        setupNumberButton(R.id.btn6, "6")
        setupNumberButton(R.id.btn7, "7")
        setupNumberButton(R.id.btn8, "8")
        setupNumberButton(R.id.btn9, "9")

        findViewById<Button>(R.id.btnPlus).setOnClickListener {
            operator = "+"
        }

        findViewById<Button>(R.id.btnMinus).setOnClickListener {
            operator = "-"
        }

        findViewById<Button>(R.id.btnMultiply).setOnClickListener {
            operator = "*"
        }

        findViewById<Button>(R.id.btnDivide).setOnClickListener {
            operator = "/"
        }

        findViewById<Button>(R.id.btnClear).setOnClickListener {
            firstNumber = ""
            secondNumber = ""
            operator = ""
            display.text = "0"
        }

        findViewById<Button>(R.id.btnEqual).setOnClickListener {

            if (firstNumber.isEmpty() || secondNumber.isEmpty()) {
                display.text = "Invalid Input"
                return@setOnClickListener
            }

            val num1 = firstNumber.toDouble()
            val num2 = secondNumber.toDouble()

            val result = when (operator) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "*" -> num1 * num2
                "/" -> {
                    if (num2 == 0.0) {
                        display.text = "Cannot divide by zero"
                        return@setOnClickListener
                    }
                    num1 / num2
                }
                else -> 0.0
            }

            display.text = result.toString()

            firstNumber = result.toString()
            secondNumber = ""
            operator = ""
        }
    }

    private fun setupNumberButton(id: Int, value: String) {
        findViewById<Button>(id).setOnClickListener {
            if (operator.isEmpty()) {
                firstNumber += value
                display.text = firstNumber
            } else {
                secondNumber += value
                display.text = secondNumber
            }
        }
    }
}