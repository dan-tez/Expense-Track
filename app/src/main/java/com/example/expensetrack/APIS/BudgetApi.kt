package com.example.expensetrack.APIS

import com.example.expensetrack.DataClass.BudgetRequest
import com.example.expensetrack.DataClass.BudgetResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface BudgetApi {

    //fetch users budgets using user_id
    @GET("/api/budgets/{user_id}")
    suspend fun getBudgets(
        @Path("user_id") userId: Int
    ): Response<List<BudgetResponse>>

    //fetch budget details using budget_id

    @GET("/api/budget/{id}")
    suspend fun getBudgetDetails(
        @Path("id") id: Int
    ): Response<BudgetResponse>

    //add new budget

    @POST("/api/budgets/{user_id}")
    suspend fun addBudget(
        @Path("user_id") userId: Int,
        @Body budget: BudgetRequest
    ): Response<BudgetResponse>


}