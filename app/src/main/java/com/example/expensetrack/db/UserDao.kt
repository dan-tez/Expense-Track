package com.example.expensetrack.db

import androidx.room.*
import androidx.room.Dao
import com.example.expensetrack.db.models.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    /**
     * Maps to: POST /users
     */
    @Insert
    suspend fun insert(user: User)

    /**
     * Maps to: PUT /users/<id>
     */
    @Update
    suspend fun update(user: User)

    /**
     * Maps to: DELETE /users/<id>
     */
    @Delete
    suspend fun delete(user: User)

    /**
     * Maps to: GET /users/<id>
     */
    @Query("SELECT * FROM users WHERE id = :id")
    fun getById(id: Int): Flow<User?>

    @Query("SELECT * FROM users WHERE username = :username")
    fun getByUsername(username: String): Flow<User?>

    @Query("SELECT * FROM users")
    fun getAll(): Flow<List<User>>
}