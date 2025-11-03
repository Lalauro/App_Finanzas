package com.example.app_finanzas_presencial.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * SahredExpense -Entidad para Gatos Compartidos entre varias personas
 */

@Entity (tableName = "shared_expenses")
    data class SharedExpense(
        @PrimaryKey(autoGenerate = true)
        val id : Long = 0,
        val creatorUser: Long,
        val totalAmount: Double,
        val descripcion : String,
        val category : ExpenseCategory,
        val date : Long = System.currentTimeMillis(),
        val participants : String,
        val settled : Boolean = false
    )
data class Participant(
    val name: String,
    val amount: Double,
    val pais: Boolean = false
)
