package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val text = findViewById<TextView>(R.id.text)
        val checkIn = findViewById<Button>(R.id.changeSize)
        val checkOut = findViewById<Button>(R.id.changeColor)
        var count = 0
        checkIn.setOnClickListener {
            count++
            text.text = count.toString()
        }
        checkOut.setOnClickListener {
            if(count > 0){
                count--
            }
            text.text = count.toString()
        }
    }
}