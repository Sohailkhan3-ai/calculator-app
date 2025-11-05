package com.example.calci

import android.graphics.Color.BLACK
import android.graphics.Color.CYAN
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import com.example.calci.R.id

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView:TextView
    private lateinit var previousCalculationTextView: TextView

    private var firstNumber = 0.0
    private var operation =""
    private var isNewOperation =true



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)
        previousCalculationTextView = findViewById(R.id.previousCalculationTextView)

        val btn0: Button = findViewById<Button>(R.id.btn0)
        val btn1: Button = findViewById<Button>(R.id.btn1)
        val btn2: Button = findViewById<Button>(R.id.btn2)
        val btn3: Button = findViewById<Button>(R.id.btn3)
        val btn4: Button = findViewById<Button>(R.id.btn4)
        val btn5: Button = findViewById<Button>(R.id.btn5)
        val btn6: Button = findViewById<Button>(R.id.btn6)
        val btn7: Button = findViewById<Button>(R.id.btn7)
        val btn8: Button = findViewById<Button>(R.id.btn8)
        val btn9: Button = findViewById<Button>(R.id.btn9)

        val add: Button = findViewById(R.id.btnPlus)
        val sub: Button = findViewById(R.id.btnMinus)
        val mul: Button = findViewById(R.id.btnMultiply)
        val div: Button = findViewById(R.id.btnDivide)
        val equal: Button = findViewById(R.id.btnEquals)
        val clear: Button = findViewById(R.id.btnClear)
        val backsapce: Button = findViewById(R.id.btnBackspace)
        val dot: Button = findViewById(R.id.btnDot)
        val percent: Button = findViewById(R.id.btnPercent)

        btn0.setOnClickListener{ appendNumber(number = "0")}
        btn1.setOnClickListener{ appendNumber(number= "1")}
        btn2.setOnClickListener{ appendNumber(number= "2")}
        btn3.setOnClickListener{ appendNumber(number= "3")}
        btn4.setOnClickListener{ appendNumber(number= "4")}
        btn5.setOnClickListener{ appendNumber(number= "5")}
        btn6.setOnClickListener{ appendNumber(number= "6")}
        btn7.setOnClickListener{ appendNumber(number= "7")}
        btn8.setOnClickListener{ appendNumber(number= "8")}
        btn9.setOnClickListener{ appendNumber(number= "9")}
        dot.setOnClickListener{ appendNumber(number=".")}



        add.setOnClickListener { setOperation("+") }
        sub.setOnClickListener { setOperation("-") }
        div.setOnClickListener { setOperation("/") }
        mul.setOnClickListener { setOperation("x") }
        percent.setOnClickListener { setOperation("%") }

        equal.setOnClickListener { calculateResult() }
        clear.setOnClickListener { clearCalculator() }
        backsapce.setOnClickListener { deleteNumber() }
    }
        private fun appendNumber(number:String){
            if(isNewOperation){
                resultTextView.text = number
                isNewOperation = false
            }else{
                resultTextView.text = "${resultTextView.text}$number"
            }
        }



        private fun setOperation(operator: String){
            firstNumber= resultTextView.text.toString().toDouble()
            operation = operator
            isNewOperation = true
            previousCalculationTextView.text = "$firstNumber $operation"
            resultTextView.text= "0"
        }

        private fun calculateResult(){
            try{
                val secondNumber : Double = resultTextView.text.toString().toDouble()
                val result :Double = when(operation){
                    "+" -> firstNumber + secondNumber
                    "-" -> firstNumber - secondNumber
                    "x" -> firstNumber * secondNumber
                    "/" -> firstNumber / secondNumber
                    else -> secondNumber
                }

                previousCalculationTextView.text = "$firstNumber $operation $secondNumber ="
                resultTextView.text = result.toString()
                isNewOperation = true
            }
            catch (e : Exception){
                resultTextView.text = "Error"
            }
        }

        private fun clearCalculator(){
            resultTextView.text = "0"
            previousCalculationTextView.text = ""
            firstNumber = 0.0
            operation = ""
            isNewOperation =true

        }

    private fun deleteNumber(){
        if(resultTextView.text.isNotEmpty() && resultTextView.text != "0.0" && resultTextView.text != "Error"){
            resultTextView.text = resultTextView.text.dropLast(1)
        }else{
           val Toast = Toast(this)
            val view:TextView = TextView(this).apply {
                text = "Invalid Operation"
//                setTextColor(color. CYAN)
//                setBackgroundColor(color. BLACK)
                setPadding(32, 16, 32, 16)

            }
            Toast.view = view
            Toast.show()
        }

    }



}