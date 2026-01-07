package com.example.interaction

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonYellow= findViewById<Button>(R.id.btnYellow)
        val buttonGreen= findViewById<Button>(R.id.btnGreen)
        val layout= findViewById<LinearLayout>(R.id.linearLayout)

        buttonYellow.setOnClickListener {
            layout.setBackgroundResource(R.color.yellow )
        }
        buttonGreen.setOnClickListener {
            layout.setBackgroundResource(R.color.green )
        }
    }
}