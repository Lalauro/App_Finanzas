package com.example.app_finanzas_presencial.data.dao

import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.app_finanzas_presencial.data.model.Budget
import com.example.app_finanzas_presencial.data.model.SharedExpense
import kotlinx.coroutines.flow.Flow

interface SharedExpenseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sharedExpenseDao: SharedExpenseDao)

    @Query (value = "SELECT * FROM shared_expenses WHERE crateUserId = :userId ORDER BY date DESC")
    fun getSharedExpensesByUser (userId: Long ): Flow<List<SharedExpense>>

    @Query ("SELECT * FROM shared_expenses WHERE createUserId = :userId AND settled = 0")
    fun getUnsettledSharedExpenses (userId: Long): Flow<List<SharedExpense>>


    @Update
    suspend fun update (sharedExpenseDao: SharedExpenseDao)

    @Delete
    suspend fun delete (sharedExpenseDao: SharedExpenseDao)

}