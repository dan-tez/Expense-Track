package com.example.expensetrack.DataClass

data class BudgetItem(
    val name: String,          // Budget name (e.g. "Groceries")
    val category: String,      // Category (e.g. "Food & Drink")
    val amount: Int,           // Budget limit amount
    val spent: Int,            // Amount already spent
    val startDate: String,       // Start date of the budget
    val endDate: String,         // End date of the budget
    val iconRes: Int , // Icon for UI
    val period: String,
    val limit : Int
) {
    val remaining: Int
        get() = (amount - spent).coerceAtLeast(0)

    val usedPercent: Int
        get() = if (amount > 0) ((spent.toDouble() / amount) * 100).toInt().coerceIn(0, 100) else 0

    val leftPercent: Int
        get() = 100 - usedPercent
}
