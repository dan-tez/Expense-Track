package com.example.expensetrack.ui.expense

import ExpenseApi
import ExpenseRequest
import ExpenseResponse
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrack.APIS.RetrofitClient.createUnAuthedApi
import kotlinx.coroutines.launch

class ExpenseViewModel : ViewModel() {

    val expenses = MutableLiveData<List<ExpenseResponse>>()
    val statusMessage = MutableLiveData<String>()

    // ✅ Fetch all expenses for a user
    fun fetchExpenses(userId: Int) {
        viewModelScope.launch {
            try {
                val api = createUnAuthedApi<ExpenseApi>()
                val response = api.getExpenses(userId)

                if (response.isSuccessful) {
                    val expenseList = response.body() ?: emptyList()
                    expenses.postValue(expenseList)
                    statusMessage.postValue("Fetched ${expenseList.size} expenses")
                    Log.d("Retrofit", "Fetched expenses: $expenseList")
                } else {
                    statusMessage.postValue("Failed to fetch expenses: ${response.code()}")
                    Log.e("Retrofit", "Fetch error body: ${response.errorBody()?.string()}")
                }
            } catch (e: Exception) {
                statusMessage.postValue("Error: ${e.message}")
                Log.e("Retrofit", "Network error: ${e.message}", e)
            }
        }
    }

    // ✅ Add new expense
    fun addExpense(userId: Int, expense: ExpenseRequest, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            try {
                val api = createUnAuthedApi<ExpenseApi>()
                val response = api.addExpense(userId, expense)

                if (response.isSuccessful) {
                    onResult(true, "Expense added successfully")
                    // Optional: Refresh list
                    fetchExpenses(userId)
                    Log.d("Retrofit", "Expense added: ${expense.name}")
                } else {
                    val errorBody = response.errorBody()?.string()
                    onResult(false, "Failed: ${response.code()} - $errorBody")
                    Log.e("Retrofit", "Add expense failed: $errorBody")
                }
            } catch (e: Exception) {
                onResult(false, e.localizedMessage ?: "Error occurred")
                Log.e("Retrofit", "Add expense exception: ${e.message}", e)
            }
        }
    }
}
