package com.example.expensetrack.db.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Represents the Income table
 */
@Entity(
    tableName = "income",
    foreignKeys = [
        ForeignKey(
            entity = User::class,
            parentColumns = ["id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["user_id"])]
)
data class Income(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "user_id")
    val userId: Int,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "source")
    val source: String?,

    @ColumnInfo(name = "amount")
    val amount: Double,

    @ColumnInfo(name = "date_received")
    val dateReceived: Date,

    @ColumnInfo(name = "notes")
    val notes: String?,

    @ColumnInfo(name = "created_at", defaultValue = "CURRENT_TIMESTAMP")
    val createdAt: Date,

    @ColumnInfo(name = "updated_at", defaultValue = "CURRENT_TIMESTAMP")
    val updatedAt: Date,

    @ColumnInfo(name = "last_updated_at", defaultValue = "CURRENT_TIMESTAMP")
    val lastUpdatedAt: Date,

    @ColumnInfo(name = "sync_status")
    val syncStatus: String
)