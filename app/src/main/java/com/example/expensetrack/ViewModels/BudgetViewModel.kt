package com.example.expensetrack.ViewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrack.APIS.BudgetApi
import com.example.expensetrack.APIS.RetrofitClient.createUnAuthedApi
import com.example.expensetrack.DataClass.BudgetItem
import kotlinx.coroutines.launch

class BudgetViewModel: ViewModel() {

    val budgets = MutableLiveData<List<BudgetItem>>()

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

}