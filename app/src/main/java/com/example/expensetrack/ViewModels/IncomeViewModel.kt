package com.example.expensetrack.ViewModels

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrack.APIS.IncomeApi
import com.example.expensetrack.APIS.RetrofitClient.createUnAuthedApi
import com.example.expensetrack.DataClass.IncomeRequest
import com.example.expensetrack.DataClass.IncomeResponse
import kotlinx.coroutines.launch

class IncomeViewModel : ViewModel() {

    val incomes = MutableLiveData<List<IncomeResponse>>()

    val statusMessage = MutableLiveData<String>()

    fun fetchIncomes(userId: Int) {

        viewModelScope.launch {

            try {

                val api = createUnAuthedApi<IncomeApi>()
                val response = api.getIncome(userId)

                if (response.isSuccessful) {
                    val incomeList = response.body() ?: emptyList()
                    incomes.postValue(incomeList)
                    statusMessage.postValue("Fetched ${incomeList.size} incomes")
                } else {
                    statusMessage.postValue("Failed to fetch incomes: ${response.code()}")
                }
            } catch (e: Exception) {
                statusMessage.postValue("Error: ${e.message}")

            }
        }
    }

    fun addIncome(userId: Int, income: IncomeRequest, onResult: (Boolean, String) -> Unit) {
        viewModelScope.launch {
            try {

                val api = createUnAuthedApi<IncomeApi>()
                val response = api.addIncome(userId, income)
                if (response.isSuccessful) {
                    onResult(true, "Income added successfully")
                    fetchIncomes(userId)
                } else {
                    val errorBody = response.errorBody()?.string()
                    onResult(false, "Failed: ${response.code()} - $errorBody")
                }

            } catch (e: Exception) {
                onResult(false, e.localizedMessage ?: "Error occurred")
            }
        }
    }
}