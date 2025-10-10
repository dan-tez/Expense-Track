package com.example.expensetrack.DataClass

import com.google.gson.annotations.SerializedName


data class BudgetRequest(
    @SerializedName("user_id")
    val userId: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("total_amount")
    val totalAmount: Double,

    @SerializedName("start_date")
    val startDate: String,

    @SerializedName("end_date")
    val endDate: String,

    @SerializedName("income_id")
    val incomeSource: Int? = null
)

data class BudgetResponse(
    @SerializedName("id")
    val id: Int,

    @SerializedName("user_id")
    val userId: Int,

    @SerializedName("name")
    val name: String,

    @SerializedName("total_amount")
    val totalAmount: Double,

    @SerializedName("start_date")
    val startDate: String,

    @SerializedName("end_date")
    val endDate: String,

    @SerializedName("income_id")
    val incomeSource: Int? = null,

    val status: String? = null,

    @SerializedName("created_at")
    val createdAt: String? = null
) {
    var spent: Double = 0.0

    val remaining: Double
        get() = (totalAmount - spent).coerceAtLeast(0.0)

    val usedPercent: Int
        get() = if (totalAmount > 0) ((spent / totalAmount) * 100).toInt().coerceIn(0, 100) else 0

    val leftPercent: Int
        get() = 100 - usedPercent

    val isOverBudget: Boolean
        get() = spent > totalAmount
}