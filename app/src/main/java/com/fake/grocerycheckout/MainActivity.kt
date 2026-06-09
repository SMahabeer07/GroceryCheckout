package com.fake.grocerycheckout

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    val itemNames = arrayOf("Apple", "Milk", "Bread", "Eggs", "Cheese")
    val itemPrices = doubleArrayOf(0.50, 2.50, 1.20, 3.00, 4.50)

    var currentIndex = 0
    val cartIndices = mutableListOf<Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvItemName = findViewById<TextView>(R.id.tvItemName)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnCheckout = findViewById<Button>(R.id.btnCheckout)

        // Show first item
        tvItemName.text = "${itemNames[currentIndex]} - $${itemPrices[currentIndex]}"

        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % itemNames.size
            tvItemName.text = "${itemNames[currentIndex]} - $${itemPrices[currentIndex]}"
        }

        btnAdd.setOnClickListener {
            cartIndices.add(currentIndex)
            Toast.makeText(this, "Added ${itemNames[currentIndex]}", Toast.LENGTH_SHORT).show()
        }

        btnCheckout.setOnClickListener {
            val intent = Intent(this, SummaryActivity::class.java)

            // Convert cart to arrays to pass via Intent
            val namesToPass = cartIndices.map { itemNames[it] }.toTypedArray()
            val pricesToPass = cartIndices.map { itemPrices[it] }.toDoubleArray()

            intent.putExtra("ITEM_NAMES", namesToPass)
            intent.putExtra("ITEM_PRICES", pricesToPass)
            startActivity(intent)
        }
    }
}