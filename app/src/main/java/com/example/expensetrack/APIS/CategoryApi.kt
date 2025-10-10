package com.example.expensetrack.api

import com.example.expensetrack.DataClass.BudgetCategoryRequest
import com.example.expensetrack.DataClass.BudgetCategoryResponse
import retrofit2.Response
import retrofit2.http.*

interface BudgetCategoryApi {

    // Get all categories for a specific budget
    @GET("/api/budgetCategories/{budgetId}")
    suspend fun getCategories(
        @Path("budgetId") budgetId: Int
    ): Response<List<BudgetCategoryResponse>>

    // Create a new budget category
    @POST("/api/budgetCategories/{budgetId}")
    suspend fun addCategory(
        @Path("budgetId") budgetId: Int,
        @Body category: BudgetCategoryRequest
    ): Response<BudgetCategoryResponse>
}
