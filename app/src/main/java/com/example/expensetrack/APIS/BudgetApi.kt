package com.example.expensetrack.APIS

import com.example.expensetrack.DataClass.BudgetItem
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface BudgetApi {

    @GET("/api/budget/{user_id}")
    suspend fun getBudgets(
        @Path("user_id") userId: Int
    ): Response<List<BudgetItem>>

    @POST("/api/budget/{user_id}")
    suspend fun addBudget(
        @Path("user_id") userId: Int,
        @Body budget: BudgetItem
    ): Response<BudgetItem>


}