package com.example.app_finanzas_presencial.data.database

import androidx.room.TypeConverters
import com.example.app_finanzas_presencial.data.model.ExpenseCategory

class Converters {
    @TypeConverters
    fun fromExpenseCategory(category: ExpenseCategory): String{
        return category.name
    }
    @TypeConverters
    fun fromExpenseCategory(value: String): ExpenseCategory{
        return ExpenseCategory.valueOf(value)
    }
}

//sqlite clse de convertidores de tipos personalizados para ROOM