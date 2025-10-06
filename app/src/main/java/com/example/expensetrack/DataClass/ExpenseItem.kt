import com.google.gson.annotations.SerializedName

data class ExpenseItem(
    //val id: Int,
    @SerializedName("user_id")
    val userId: Int,
    val amount: Double,
    @SerializedName("budget_id")
    val budgetId: Int?,
    @SerializedName("category_id")
    val categoryId: Int?,
    //@SerializedName("payment_method")
    //val paymentMethod: String?,
    val name: String,
    val details: String,
    @SerializedName("expense_date")
    val expenseDate: String,
)
