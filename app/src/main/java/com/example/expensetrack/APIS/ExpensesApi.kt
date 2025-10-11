import retrofit2.Response
import retrofit2.http.*

interface ExpenseApi {

    // Get all expenses for a user
    @GET("/api/expenses/{user_id}")
    suspend fun getExpenses(
        @Path("user_id") userId: Int
    ): Response<List<ExpenseResponse>>

    // Add a new expense for a user
    @POST("/api/expenses/{user_id}")
    suspend fun addExpense(
        @Path("user_id") userId: Int,
        @Body expense: ExpenseRequest
    ): Response<ExpenseResponse>

    @GET("/api/expenses/details/{expense_id}")
    suspend fun getExpenseDetails(
        @Path("expense_id") expenseId: Int
    ): Response<ExpenseResponse>
}
