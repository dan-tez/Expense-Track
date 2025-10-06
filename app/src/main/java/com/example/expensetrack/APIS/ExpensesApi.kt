import retrofit2.Response
import retrofit2.http.*

interface ExpenseApi {

    // Get all expenses for a user
    @GET("/api/expenses/{user_id}")
    suspend fun getExpenses(@Path("user_id") userId: Int): Response<List<ExpenseItem>>

    // Add a new expense for a user
    @POST("/api/expenses/{user_id}")
    suspend fun addExpense(
        @Path("user_id") userId: Int,
        @Body expense: ExpenseItem
    ): Response<Map<String, String>>
}
