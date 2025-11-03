package com.example.app_finanzas_presencial.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey


/**
 * Budget - Entidad que representa un presupuesto mensual
 */
@Entity(tableName =  "budgets")
data class Budget(
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0,
    val creatoruserId : Long,
    val category: ExpenseCategory,
    val monthlyLimit: Double,
    val month : Int,
    val year : Int,
    val createAt : Long = System.currentTimeMillis()

    )

