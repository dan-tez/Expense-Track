package com.example.expensetrack.ViewModels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrack.APIS.BudgetApi
import com.example.expensetrack.APIS.RetrofitClient.createUnAuthedApi
import com.example.expensetrack.DataClass.BudgetRequest
import com.example.expensetrack.DataClass.BudgetResponse
import kotlinx.coroutines.launch

class BudgetViewModel: ViewModel() {

    val budgets = MutableLiveData<List<BudgetResponse>>()

    val  statusMessage = MutableLiveData<String>()

    fun fetchBudgets(userId: Int) {

        viewModelScope.launch {

            try {
                val api = createUnAuthedApi<BudgetApi>()
                val response = api.getBudgets(userId)

                if (response.isSuccessful) {
                    val budgetList = response.body() ?: emptyList()
                    budgets.postValue(budgetList)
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


}