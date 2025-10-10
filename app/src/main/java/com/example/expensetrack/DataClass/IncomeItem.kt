package com.example.expensetrack.DataClass

import com.google.gson.annotations.SerializedName

data class IncomeRequest(
    @SerializedName("user_id")
    val userId: Int,

    val amount: Double,
    val name: String,
    val source: String,
    val notes: String,

    @SerializedName("date_received")
    val dateReceived: String
)

data class IncomeResponse(
    @SerializedName("id")
    val id: Int,

    @SerializedName("user_id")
    val userId: Int,

    val amount: Double,
    val name: String,
    val source: String,
    val notes: String,

    @SerializedName("date_received")
    val dateReceived: String
)
