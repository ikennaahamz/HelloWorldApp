package com.example.helloworldapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get references to the TextView and Button
        val helloText = findViewById<TextView>(R.id.helloText)
        val changeTextButton = findViewById<Button>(R.id.changeTextButton)

        // Set a click listener on the button
        changeTextButton.setOnClickListener {
            helloText.text = "You clicked the button!"
        }
    }
}