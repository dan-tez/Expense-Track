package com.example.expensetrack.DataClass

import com.google.gson.annotations.SerializedName


data class BudgetCategoryResponse(
    val id: Int,
    @SerializedName("budget_id")
    val budgetId: Int,
    val name: String,
    val description: String,
    @SerializedName("allocated_amount")
    val allocatedAmount: Int,
    @SerializedName("created_at")
    val createdAt: String,
    @SerializedName("updated_at")
    val updatedAt: String
)

data class BudgetCategoryRequest(
    @SerializedName("budget_id")
    val budgetId: Int,
    val name: String,
    val description: String,
    @SerializedName("allocated_amount")
    val allocatedAmount: Double
)
