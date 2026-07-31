package com.example.partypreptracker

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

/**
 * Detailed View Screen: displays every party item's name, category, quantity
 * and comments by LOOPING over the parallel arrays in PartyData, and lets the
 * user navigate back to the Main Screen.
 */
class DetailedViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailedview)

        val containerItems: LinearLayout = findViewById(R.id.containerItems)
        val btnBackToHome: Button = findViewById(R.id.btnBackToHome)

        // Loop through the parallel arrays (all four share the same index)
        // and build one "card" view per party item.
        for (i in PartyData.itemNames.indices) {
            val card = buildItemCard(
                name = PartyData.itemNames[i],
                category = PartyData.categories[i],
                quantity = PartyData.quantities[i],
                comment = PartyData.comments[i]
            )
            containerItems.addView(card)
        }

        // Navigation: return to the Main Screen.
        btnBackToHome.setOnClickListener {
            finish()
        }
    }

    /** Builds a small coloured card TextView for a single party item. */
    private fun buildItemCard(
        name: String,
        category: String,
        quantity: Int,
        comment: String
    ): TextView {
        val categoryColor = when (category.trim().lowercase()) {
            "supplies" -> ContextCompat.getColor(this, R.color.party_blue)
            "beverages" -> ContextCompat.getColor(this, R.color.party_red)
            "snacks" -> ContextCompat.getColor(this, R.color.party_yellow)
            else -> ContextCompat.getColor(this, R.color.party_purple)
        }

        val textView = TextView(this)
        textView.text = "🎈 $name\nCategory: $category\nQuantity: $quantity\nComments: $comment"
        textView.setTextColor(Color.WHITE)
        textView.setBackgroundColor(categoryColor)
        textView.textSize = 15f
        textView.setPadding(24, 20, 24, 20)
        textView.gravity = Gravity.START

        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
        params.setMargins(0, 0, 0, 16)
        textView.layoutParams = params

        return textView
    }
}
