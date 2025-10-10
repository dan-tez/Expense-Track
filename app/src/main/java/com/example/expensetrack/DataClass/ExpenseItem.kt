import com.google.gson.annotations.SerializedName

data class ExpenseRequest(
    @SerializedName("user_id")
    val userId: Int,

    val amount: Double,

    @SerializedName("budget_id")
    val budgetId: Int? = null,

    @SerializedName("category_id")
    val categoryId: Int? = null,

    val name: String,

    val details: String,

    @SerializedName("expense_date")
    val expenseDate: String
)

data class ExpenseResponse(
    @SerializedName("id")
    val id: Int,

    @SerializedName("user_id")
    val userId: Int,

    val amount: Double,

    @SerializedName("budget_id")
    val budgetId: Int?,

    @SerializedName("category_id")
    val categoryId: Int?,

    val name: String,

    val details: String,

    @SerializedName("expense_date")
    val expenseDate: String
)
