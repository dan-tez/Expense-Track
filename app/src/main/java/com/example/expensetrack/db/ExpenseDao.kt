package com.example.expensetrack.db

import androidx.room.*
import com.example.budgetapp.db.Expense
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    /**
     * Maps to: POST /expenses
     */
    @Insert
    suspend fun insert(expense: Expense)

    /**
     * Maps to: PUT /expenses/<id>
     */
    @Update
    suspend fun update(expense: Expense)

    /**
     * Maps to: DELETE /expenses/<id>
     */
    @Delete
    suspend fun delete(expense: Expense)

    /**
     * Maps to: GET /expenses/<id>
     */
    @Query("SELECT * FROM expenses WHERE id = :id")
    fun getById(id: Int): Flow<Expense?>

    @Query("SELECT * FROM expenses WHERE user_id = :userId ORDER BY expense_date DESC")
    fun getExpensesForUser(userId: Int): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE budget_id = :budgetId ORDER BY expense_date DESC")
    fun getExpensesForBudget(budgetId: Int): Flow<List<Expense>>

    @Query("SELECT * FROM expenses WHERE category_id = :categoryId ORDER BY expense_date DESC")
    fun getExpensesForCategory(categoryId: Int): Flow<List<Expense>>
}