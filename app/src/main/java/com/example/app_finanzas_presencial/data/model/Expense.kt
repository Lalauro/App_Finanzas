package com.example.app_finanzas_presencial.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey


/**
 * Expense - Entidad que representa un gasto y estara en la base de datos
 *
 * Esta clase almacena todos los gastos que registra el usuario
 */
@Entity (tableName = "expenses")
data class Expense(
    @PrimaryKey (autoGenerate = true)
    val id: Long=0,
    val userId : Long,
    val amount : Double,
    val category : ExpenseCategory,
    val description : String,
    val date: Long = System.currentTimeMillis(),
    val isRecurring : Boolean = false


)
