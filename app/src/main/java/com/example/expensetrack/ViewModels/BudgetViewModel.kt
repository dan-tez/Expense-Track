package com.example.expensetrack.ViewModels

import ExpenseResponse
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrack.APIS.BudgetApi
import com.example.expensetrack.APIS.RetrofitClient.createUnAuthedApi
import com.example.expensetrack.DataClass.BudgetCategoryResponse
import com.example.expensetrack.DataClass.BudgetRequest
import com.example.expensetrack.DataClass.BudgetResponse
import com.example.expensetrack.api.BudgetCategoryApi
import kotlinx.coroutines.launch

class BudgetViewModel: ViewModel() {

    val budgets = MutableLiveData<List<BudgetResponse>>()

    val  statusMessage = MutableLiveData<String>()

    private val _categories = MutableLiveData<List<BudgetCategoryResponse>>()
    val categories: LiveData<List<BudgetCategoryResponse>> = _categories

    private val _statusMessage = MutableLiveData<String>()
    fun fetchBudgets(userId: Int, onResult: (List<BudgetResponse>?) -> Unit) {

        viewModelScope.launch {

            try {
                val api = createUnAuthedApi<BudgetApi>()
                val response = api.getBudgets(userId)

                if (response.isSuccessful) {
                    val budgetList = response.body() ?: emptyList()
                    budgets.postValue(budgetList)
                    statusMessage.postValue("Fetched ${budgetList.size} budgets")
                    onResult(budgetList)
                } else {
                    statusMessage.postValue("Failed to fetch budgets: ${response.code()}")
                }
            } catch (e: Exception) {
                statusMessage.postValue("Error: ${e.message}")

            }

        }
    }

    fun addBudget(userId: Int, budget: BudgetRequest, callback: (Boolean) -> Unit) {
        viewModelScope.launch {
            try {
                val api = createUnAuthedApi<BudgetApi>()
                val response = api.addBudget(userId, budget)

                if (response.isSuccessful) {
                    val newBudget = response.body()
                    if (newBudget != null) {
                        val currentList = budgets.value?.toMutableList() ?: mutableListOf()
                        currentList.add(newBudget)
                        budgets.postValue(currentList)
                        statusMessage.postValue("Budget added successfully")

                        callback(true) // ✅ success
                    } else {
                        statusMessage.postValue("Failed to add budget: Response body is null")
                        callback(false) // ❌ failed
                    }
                } else {
                    statusMessage.postValue("Failed to add budget: ${response.code()}")
                    callback(false) // ❌ failed
                }
            } catch (e: Exception) {
                statusMessage.postValue("Error: ${e.message}")
                callback(false) // ❌ failed
            }
        }
    }

    fun fetchBudgetDetails(budgetId: Int, onResult: (BudgetResponse?) -> Unit) {
        viewModelScope.launch {
            try {
                val api = createUnAuthedApi<BudgetApi>()
                val response = api.getBudgetDetails(budgetId) // create this endpoint in your API
                if (response.isSuccessful) {
                    onResult(response.body())
                } else {
                    onResult(null)
                }
            } catch (e: Exception) {
                onResult(null)
            }
        }
    }

    fun fetchCategories(budgetId: Int, onResult: (List<BudgetCategoryResponse>?) -> Unit) {
        viewModelScope.launch {
            try {
                val api = createUnAuthedApi<BudgetCategoryApi>()
                val response = api.getCategories(budgetId)
                if (response.isSuccessful) {
                    val categories = response.body()
                    _categories.postValue(categories)
                    onResult(categories) // ✅ Call the callback here
                } else {
                    _statusMessage.postValue("Failed to load categories: ${response.code()}")
                    onResult(null)
                }
            } catch (e: Exception) {
                _statusMessage.postValue("Error: ${e.message}")
                onResult(null)
            }
        }
    }


}