package com.example.partypreptracker

/**
 * PartyData is a singleton (Kotlin "object") that lives for as long as the app process
 * is alive, so every Activity sees the same data without needing a database.
 *
 * The four lists below are PARALLEL ARRAYS: the item at index i in each list all
 * describe the SAME party item. e.g. itemNames[0], categories[0], quantities[0] and
 * comments[0] all belong to "Paper Cups".
 */
object PartyData {

    // ---- Parallel arrays (implemented as MutableList so new items can be added) ----
    val itemNames = mutableListOf("Paper Cups", "Soda Bottles", "Potato Chips")
    val categories = mutableListOf("Supplies", "Beverages", "Snacks")
    val quantities = mutableListOf(50, 10, 5)
    val comments = mutableListOf(
        "Red ones for the theme",
        "Mix of cola and orange",
        "Large bags only"
    )

    /**
     * Adds a new party item across all four parallel arrays at the same time,
     * keeping every array the same length and every index aligned.
     */
    fun addItem(name: String, category: String, quantity: Int, comment: String) {
        itemNames.add(name)
        categories.add(category)
        quantities.add(quantity)
        comments.add(comment)
    }

    /** Returns how many distinct party items have been prepared (i.e. array size). */
    fun getItemCount(): Int {
        return itemNames.size
    }

    /**
     * Uses a LOOP to add up every quantity across the parallel arrays and
     * returns the total number of individual items prepared for the party.
     */
    fun getTotalQuantity(): Int {
        var total = 0
        for (index in quantities.indices) {
            total += quantities[index]
        }
        return total
    }

    /**
     * Builds a single formatted string describing every item, by LOOPING over
     * the parallel arrays and reading the same index from each one.
     */
    fun buildFullPartyList(): String {
        val builder = StringBuilder()
        for (i in itemNames.indices) {
            builder.append("Item: ${itemNames[i]}\n")
            builder.append("Category: ${categories[i]}\n")
            builder.append("Quantity: ${quantities[i]}\n")
            builder.append("Comments: ${comments[i]}\n")
            builder.append("------------------------------\n")
        }
        return builder.toString()
    }
}
