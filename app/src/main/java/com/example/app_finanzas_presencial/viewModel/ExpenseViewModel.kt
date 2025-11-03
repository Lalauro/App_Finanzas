package com.example.app_finanzas_presencial.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.app_finanzas_presencial.data.database.AppDatabase
import com.example.app_finanzas_presencial.data.model.Expense
import com.example.app_finanzas_presencial.data.model.ExpenseCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.Calendar

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {


    // PASO 1: Inicializar el DAO
    private val expenseDao = AppDatabase.getDatabase(application).expenseDao()

    // PASO 2-3: Estados privado y público para gastos
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expenses: StateFlow<List<Expense>> = _expenses

    // PASO 4-5: Estados privado y público para total
    private val _totalExpenses = MutableStateFlow(0.0)
    val totalExpenses: StateFlow<Double> = _totalExpenses

    // PASO 6: Implementar loadExpenses(userId: Long)
    fun loadExpenses(userId: Long) {
        viewModelScope.launch {
            // Cargar todos los gastos del usuario
            val expensesList = expenseDao.getAllExpenses(userId)
            _expenses.value = gastos

            // Calcular y actualizar el total
            _totalExpenses.value = gastos.sumOf { it.amount }
        }
    }

    // PASO 7: Implementar loadExpensesByMonth(userId, month, year)
    fun loadExpensesByMonth(userId: Long, month: Int, year: Int) {
        viewModelScope.launch {
            // Paso 1: Crear Calendar con fecha inicio del mes
            val calendar = Calendar.getInstance()
            calendar.set(year, month - 1, 1, 0, 0, 0) // month - 1 porque Calendar es 0-based
            calendar.set(Calendar.MILLISECOND, 0) // Asegurar milisegundos en 0
            val startDate = calendar.timeInMillis

            // Paso 2: Calcular fin del mes (inicio del mes siguiente)
            calendar.add(Calendar.MONTH, 1) // Avanzar 1 mes
            val endDate = calendar.timeInMillis

            // Paso 3: Cargar gastos del rango
            expenseDao.getExpensesByDateRange(userId, startDate, endDate).collect { gastos ->
                _expenses.value = gastos
            }

            // Paso 4: Cargar total de gastos del rango
            expenseDao.getTotalExpensesByDateRange(userId, startDate, endDate).collect { total ->
                _totalExpenses.value = total ?: 0.0 // Si es null, usar 0.0
            }
        }
    }

    // PASO 8: Implementar addExpense(userId, amount, category, description)
    fun addExpense(userId: Long, amount: Double, category:  ExpenseCategory, description: String) {
        viewModelScope.launch {
            // Crear el nuevo gasto
            val newExpense = Expense(
                userId = userId,
                amount = amount,
                category = category,
                description = description,
                date = System.currentTimeMillis() // Fecha actual en milisegundos
            )

            // Insertar en la base de datos
            expenseDao.insertExpense(newExpense)

            // Recargar los gastos para actualizar la UI
            loadExpenses(userId)
        }
    }

    // PASO 9: Implementar deleteExpense(expense)
    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            // Eliminar el gasto de la base de datos
            expenseDao.deleteExpense(expense)

            // Actualizar la lista y el total
            val updatedList = _expenses.value.filter { it.id != expense.id }
            _expenses.value = updatedList
            _totalExpenses.value = updatedList.sumOf { it.amount }
        }
    }

    // PASO 10: Implementar getExpensesByCategory(userId)
    fun getExpensesByCategory(userId: Long): Map<ExpenseCategory, Double> {
        // Agrupar los gastos actuales por categoría y sumar los montos
        return _expenses.value
            .filter { it.userId == userId }
            .groupBy { it.category }
            .mapValues { entry ->
                entry.value.sumOf { it.amount }
            }
    }
}