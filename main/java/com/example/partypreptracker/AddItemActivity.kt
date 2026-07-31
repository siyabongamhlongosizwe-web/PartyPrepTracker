package com.example.partypreptracker

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

/**
 * Add Item screen: takes user input for a new party item and adds it to
 * the parallel arrays stored in PartyData.
 */
class AddItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        val etItemName: EditText = findViewById(R.id.etItemName)
        val etCategory: EditText = findViewById(R.id.etCategory)
        val etQuantity: EditText = findViewById(R.id.etQuantity)
        val etComments: EditText = findViewById(R.id.etComments)

        val btnSaveItem: Button = findViewById(R.id.btnSaveItem)
        val btnBackFromAdd: Button = findViewById(R.id.btnBackFromAdd)

        btnSaveItem.setOnClickListener {
            val name = etItemName.text.toString().trim()
            val category = etCategory.text.toString().trim()
            val quantityText = etQuantity.text.toString().trim()
            val comment = etComments.text.toString().trim()

            // Basic user-input validation.
            if (name.isEmpty() || category.isEmpty() || quantityText.isEmpty()) {
                Toast.makeText(
                    this,
                    "Please fill in item name, category and quantity",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            val quantity = quantityText.toIntOrNull()
            if (quantity == null) {
                Toast.makeText(this, "Quantity must be a number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val finalComment = if (comment.isEmpty()) "No comments" else comment

            // Add the new item across all four parallel arrays.
            PartyData.addItem(name, category, quantity, finalComment)

            Toast.makeText(this, "$name added to party list!", Toast.LENGTH_SHORT).show()
            finish() // navigate back to Main Screen
        }

        btnBackFromAdd.setOnClickListener {
            finish() // navigate back to Main Screen without saving
        }
    }
}
