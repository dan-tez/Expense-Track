package com.example.expensetrack.DataClass

data class TransactionItem(
    val name: String,        // e.g. "Fresh Foods Market"
    val category: String,    // e.g. "Groceries"
    val amount: Double,      // e.g. -45.20
    val date: String,        // e.g. "2025-09-30"
    val notes: String? = null,   // optional notes, show in details
    val budget: String? = null   // optional budget category (e.g. "Monthly Groceries")
)
