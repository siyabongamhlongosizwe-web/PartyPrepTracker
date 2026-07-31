package com.example.partypreptracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 * Main Screen: shows the total number of party items prepared (calculated
 * with a loop inside PartyData) and lets the user navigate to either the
 * Add Item screen or the Detailed View (party list) screen.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var tvTotalItems: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvTotalItems = findViewById(R.id.tvTotalItems)

        val btnAddItem: Button = findViewById(R.id.btnAddItem)
        val btnViewPartyList: Button = findViewById(R.id.btnViewPartyList)

        // Navigate to the Add Item screen.
        btnAddItem.setOnClickListener {
            startActivity(Intent(this, AddItemActivity::class.java))
        }

        // Navigate to the Detailed View screen.
        btnViewPartyList.setOnClickListener {
            startActivity(Intent(this, DetailedViewActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        // Refresh the total every time we come back to this screen
        // (e.g. after adding a new item), using the loop in PartyData.
        tvTotalItems.text = PartyData.getTotalQuantity().toString()
    }
}
