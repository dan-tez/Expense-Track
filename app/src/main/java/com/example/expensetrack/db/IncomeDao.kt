package com.example.expensetrack.db

import androidx.room.*
import com.example.expensetrack.db.models.Income
import kotlinx.coroutines.flow.Flow

@Dao
interface IncomeDao {
    /**
     * Maps to: POST /income
     */
    @Insert
    suspend fun insert(income: Income)

    /**
     * Maps to: PUT /income/<id>
     */
    @Update
    suspend fun update(income: Income)

    /**
     * Maps to: DELETE /income/<id>
     */
    @Delete
    suspend fun delete(income: Income)

    /**
     * Maps to: GET /income/<id>
     */
    @Query("SELECT * FROM income WHERE id = :id")
    fun getById(id: Int): Flow<Income?>

    @Query("SELECT * FROM income WHERE user_id = :userId ORDER BY date_received DESC")
    fun getIncomeForUser(userId: Int): Flow<List<Income>>
}