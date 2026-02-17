package com.example.techloungecheck

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val checkInButton: Button = findViewById(R.id.checkin)
        val checkOutButton: Button = findViewById(R.id.checkout)
        val countText: TextView = findViewById(R.id.text)

        var count = 0

        checkInButton.setOnClickListener {
            count++
            countText.text = count.toString()
        }

        checkOutButton.setOnClickListener {
            if (count > 0) {
                count--
                countText.text = count.toString()
            }
        }
    }
}
