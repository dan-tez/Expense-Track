package com.example.expensetrack.DataClass

data class TransactionItem(
    val title: String,
    val subtitle: String,
    val amount: String,
    val isExpense: Boolean,
    val iconRes: Int
)
