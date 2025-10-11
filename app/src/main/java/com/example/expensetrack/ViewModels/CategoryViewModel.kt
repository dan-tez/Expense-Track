package com.example.expensetrack.ViewModels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrack.APIS.RetrofitClient.createUnAuthedApi
import com.example.expensetrack.DataClass.BudgetCategoryRequest
import com.example.expensetrack.DataClass.BudgetCategoryResponse
import com.example.expensetrack.api.BudgetCategoryApi
import kotlinx.coroutines.launch

class CategoryViewModel : ViewModel() {

    private val _categories = MutableLiveData<List<BudgetCategoryResponse>>()
    val categories: LiveData<List<BudgetCategoryResponse>> = _categories

    private val _statusMessage = MutableLiveData<String>()
    val statusMessage: LiveData<String> = _statusMessage

    // Example Retrofit API
    private val api = createUnAuthedApi<BudgetCategoryApi>()

    fun fetchCategories(budgetId: Int, onResult: (List<BudgetCategoryResponse>?) -> Unit) {
        viewModelScope.launch {
            try {
                val response = api.getCategories(budgetId)
                if (response.isSuccessful) {
                    _categories.postValue(response.body())
                    onResult(response.body())
                } else {
                    _statusMessage.postValue("Failed to load categories: ${response.code()}")
                }
            } catch (e: Exception) {
                _statusMessage.postValue("Error: ${e.message}")
            }
        }
    }

    fun addCategory(budgetId: Int,categoryRequest: BudgetCategoryRequest) {
        viewModelScope.launch {
            try {
                val response = api.addCategory(budgetId  , categoryRequest)
                if (response.isSuccessful) {
                    // Add new category to existing list
                    val updatedList = (_categories.value?.toMutableList() ?: mutableListOf())
                    response.body()?.let { updatedList.add(it) }
                    _categories.postValue(updatedList)
                    _statusMessage.postValue("Category added successfully")
                } else {
                    _statusMessage.postValue("Failed to add category: ${response.code()}")
                }
            } catch (e: Exception) {
                _statusMessage.postValue("Error: ${e.message}")
            }
        }
    }
}
