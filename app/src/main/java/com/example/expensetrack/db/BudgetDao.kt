package com.example.expensetrack.db

import androidx.room.*
import com.example.expensetrack.db.models.Budget
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetDao {
    /**
     * Maps to: POST /budget
     */
    @Insert
    suspend fun insert(budget: Budget)

    /**
     * Maps to: PUT /budget/<id>
     */
    @Update
    suspend fun update(budget: Budget)

    /**
     * Maps to: DELETE /budget/<id>
     */
    @Delete
    suspend fun delete(budget: Budget)

    /**
     * Maps to: GET /budget/<id>
     */
    @Query("SELECT * FROM budget WHERE id = :id")
    fun getById(id: Int): Flow<Budget?>

    @Query("SELECT * FROM budget WHERE user_id = :userId ORDER BY start_date DESC")
    fun getBudgetsForUser(userId: Int): Flow<List<Budget>>
}