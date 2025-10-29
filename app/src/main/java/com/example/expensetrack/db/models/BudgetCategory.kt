package com.example.expensetrack.db.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.Date

/**
 * Represents the Budget Categories table
 */
@Entity(
    tableName = "budget_categories",
    foreignKeys = [
        ForeignKey(
            entity = Budget::class,
            parentColumns = ["id"],
            childColumns = ["budget_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = BudgetCategory::class,
            parentColumns = ["id"],
            childColumns = ["parent_category_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [
        Index(value = ["budget_id"]),
        Index(value = ["parent_category_id"])
    ]
)
data class BudgetCategory(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "budget_id")
    val budgetId: Int,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "description")
    val description: String?,

    @ColumnInfo(name = "allocated_amount")
    val allocatedAmount: Double,

    @ColumnInfo(name = "parent_category_id")
    val parentCategoryId: Int?,

    @ColumnInfo(name = "created_at", defaultValue = "CURRENT_TIMESTAMP")
    val createdAt: Date,

    @ColumnInfo(name = "updated_at", defaultValue = "CURRENT_TIMESTAMP")
    val updatedAt: Date,

    @ColumnInfo(name = "last_updated_at", defaultValue = "CURRENT_TIMESTAMP")
    val lastUpdatedAt: Date,

    @ColumnInfo(name = "sync_status")
    val syncStatus: String
)