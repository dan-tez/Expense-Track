package com.example.expensetrack.APIS

import com.example.expensetrack.DataClass.IncomeRequest
import com.example.expensetrack.DataClass.IncomeResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface IncomeApi{

    @GET("/api/income/{user_id}")
    suspend fun getIncome(
        @Path("user_id") userId: Int
    ): Response<List<IncomeResponse>>

    @POST("/api/income/{user_id}")
    suspend fun addIncome(
        @Path("user_id") userId: Int,
        @Body income: IncomeRequest
    ): Response<IncomeResponse>
}

