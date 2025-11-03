package com.example.app_finanzas_presencial.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.app_finanzas_presencial.data.model.Expense
import com.example.app_finanzas_presencial.data.model.ExpenseCategory
import kotlinx.coroutines.flow.Flow

interface ExpenseDao {

    @Dao
    interface ExpenseDao {

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        suspend fun insertExpense(expense: Expense)

        /**
         * Obtener TODOS los gastos de un usuario (para ExpenseViewModel)
         * CAMBIADO: Retorna List en lugar de Flow para compatibilidad con ViewModel
         */
        @Query("SELECT * FROM expenses WHERE userId = :userId ORDER BY date DESC")
        suspend fun getAllExpenses(userId: Long): List<Expense>

        /**
         * Obtener gastos filtrados por MES y AÑO (para ExpenseViewModel)
         * Usa strftime para extraer mes y año de la fecha en milisegundos
         */
        @Query(
            """
        SELECT * FROM expenses 
        WHERE userId = :userId 
        AND strftime('%m', date/1000, 'unixepoch') = :month 
        AND strftime('%Y', date/1000, 'unixepoch') = :year 
        ORDER BY date DESC
    """
        )
        suspend fun getExpensesByMonth(userId: Long, month: String, year: String): List<Expense>

        /**
         * Eliminar un gasto (para ExpenseViewModel)
         */
        @Delete
        suspend fun deleteExpense(expense: Expense)

        // ========== MÉTODOS ADICIONALES QUE YA TENÍAS ==========

        @Query("SELECT * FROM expenses WHERE userId = :userId ORDER BY date DESC")
        fun getExpensesByUser(userId: Long): Flow<List<Expense>>

        @Query("SELECT * FROM expenses WHERE userId = :userId AND category = :category ORDER BY date DESC")
        fun getExpensesByCategory(userId: Long, category: ExpenseCategory): Flow<List<Expense>>

        @Query("SELECT * FROM expenses WHERE userId = :userId AND date BETWEEN :startDate AND :endDate ORDER BY date DESC")
        fun getExpensesByDateRange(
            userId: Long,
            startDate: Long,
            endDate: Long
        ): Flow<List<Expense>>

        @Query("SELECT SUM(amount) FROM expenses WHERE userId = :userId AND date BETWEEN :startDate AND :endDate")
        fun getTotalExpensesByDateRange(userId: Long, startDate: Long, endDate: Long): Flow<Double?>

        @Query("SELECT SUM(amount) FROM expenses WHERE userId = :userId AND category = :category AND date BETWEEN :startDate AND :endDate")
        fun getTotalExpensesByCategoryAndDateRange(
            userId: Long,
            category: ExpenseCategory,
            startDate: Long,
            endDate: Long
        ): Flow<Double?>

        @Update
        suspend fun update(expense: Expense)

        @Delete
        suspend fun delete(expense: Expense)
    }
}