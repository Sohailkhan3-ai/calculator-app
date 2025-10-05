package com.example.calci

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calci.R.id

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val btn0:Button = findViewById<Button>(R.id.btn0)
        val btn1: Button = findViewById<Button>(R.id.btn1)
        val btn2:Button = findViewById<Button>(R.id.btn2)
        val btn3: Button = findViewById<Button>(R.id.btn3)
        val btn4:Button = findViewById<Button>(R.id.btn4)
        val btn5: Button = findViewById<Button>(R.id.btn5)
        val btn6:Button = findViewById<Button>(R.id.btn6)
        val btn7: Button = findViewById<Button>(R.id.btn7)
        val btn8:Button = findViewById<Button>(R.id.btn8)
        val btn9: Button = findViewById<Button>(R.id.btn9)

        val add:Button = findViewById(R.id.btnPlus)
        val  sub:Button = findViewById(R.id.btnMinus)
        val mul:Button = findViewById(R.id.btnMultiply)
        val div:Button = findViewById(R.id.btnDivide)
        val equal:Button = findViewById(R.id.btnEquals)
        val clear:Button = findViewById(R.id.btnClear)
        val backsapce:Button = findViewById(R.id.btnBackspace)
        val dot:Button = findViewById(R.id.btnDot)
        val percent:Button = findViewById(R.id.btnPercent)

}
}