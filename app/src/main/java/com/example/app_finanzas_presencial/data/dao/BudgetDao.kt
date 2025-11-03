package com.example.app_finanzas_presencial.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.app_finanzas_presencial.data.model.Budget
import com.example.app_finanzas_presencial.data.model.ExpenseCategory
import com.example.app_finanzas_presencial.data.model.User
import kotlinx.coroutines.flow.Flow
import java.time.Month
import java.time.Year

@Dao
interface BudgetDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(budget: Budget): Long

    @Update
    suspend fun update (budget: Budget)

    @Delete
    suspend fun delete (budget: Budget)

    @Query ("SELECT * FROM budgets WHERE creatoruserId= :userId AND month = :month AND year = :year ")
    fun getBudgetsByMonthYear (userId: Long, month: Month, year: Year): Flow<List<Budget>>

    @Query ("SELECT * FROM budgets WHERE creatoruserId= :userId AND category = :category AND month = :month AND year= :year LIMIT 1")
    fun getBudgetsByMonthYear (userId: Long, category: ExpenseCategory, month: Month, year: Year): Flow<List<Budget?>>






}