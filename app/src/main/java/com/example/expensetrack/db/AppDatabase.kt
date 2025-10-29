package com.example.expensetrack.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.expensetrack.db.models.BudgetCategory
import com.example.budgetapp.db.Expense
import com.example.expensetrack.db.models.Budget
import com.example.expensetrack.db.models.Income
import com.example.expensetrack.db.models.User

@Database(
    entities = [
        User::class,
        Budget::class,
        BudgetCategory::class,
        Income::class,
        Expense::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun budgetDao(): BudgetDao
    abstract fun budgetCategoryDao(): BudgetCategoryDao
    abstract fun incomeDao(): IncomeDao
    abstract fun expenseDao(): ExpenseDao

}