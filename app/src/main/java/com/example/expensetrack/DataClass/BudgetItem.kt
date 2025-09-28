package com.example.expensetrack.DataClass

data class BudgetItem(
    val category: String,
    val spent: Int,
    val limit: Int,
    val leftPercent: Int,
    val iconRes: Int,
    val period: String
)
