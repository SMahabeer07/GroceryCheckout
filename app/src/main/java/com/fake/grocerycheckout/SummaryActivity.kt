package com.fake.grocerycheckout

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SummaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_summary)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvSummary = findViewById<TextView>(R.id.tvSummary)
        val btnBack = findViewById<Button>(R.id.btnBack)

        btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val names = intent.getStringArrayExtra("ITEM_NAMES")
        val prices = intent.getDoubleArrayExtra("ITEM_PRICES")

        var displayString = "Your Receipt:\n\n"
        var totalPrice = 0.0

        if (names != null && prices != null) {
            // Loop through parallel arrays using index
            for (i in names.indices) {
                displayString += "${names[i]}: $${prices[i]}\n"
                totalPrice += prices[i]
            }
        }

        displayString += "\nTotal: R${String.format("%.2f", totalPrice)}"
        tvSummary.text = displayString
    }

}