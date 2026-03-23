package com.example.expensetrack.db

import androidx.room.*
import com.example.expensetrack.db.models.BudgetCategory
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetCategoryDao {
    /**
     * Maps to: POST /budget_categories
     */
    @Insert
    suspend fun insert(category: BudgetCategory)

    /**
     * Maps to: PUT /budget_categories/<id>
     */
    @Update
    suspend fun update(category: BudgetCategory)

    /**
     * Maps to: DELETE /budget_categories/<id>
     */
    @Delete
    suspend fun delete(category: BudgetCategory)

    /**
     * Maps to: GET /budget_categories/<id>
     */
    @Query("SELECT * FROM budget_categories WHERE id = :id")
    fun getById(id: Int): Flow<BudgetCategory?>

    // --- Helper Functions ---

    @Query("SELECT * FROM budget_categories WHERE budget_id = :budgetId")
    fun getCategoriesForBudget(budgetId: Int): Flow<List<BudgetCategory>>
}