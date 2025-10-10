package com.example.expensetrack.APIS

import com.example.expensetrack.DataClass.BudgetRequest
import com.example.expensetrack.DataClass.BudgetResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface BudgetApi {

    @GET("/api/budgets/{user_id}")
    suspend fun getBudgets(
        @Path("user_id") userId: Int
    ): Response<List<BudgetResponse>>

    @GET("/api/budget/{id}")
    suspend fun getBudgetDetails(@Path("id") id: Int): Response<BudgetResponse>

    @POST("/api/budget/{user_id}")
    suspend fun addBudget(
        @Path("user_id") userId: Int,
        @Body budget: BudgetRequest
    ): Response<BudgetResponse>


}