package com.example.app_finanzas_presencial.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.app_finanzas_presencial.data.dao.BudgetDao
import com.example.app_finanzas_presencial.data.dao.ExpenseDao
import com.example.app_finanzas_presencial.data.dao.SharedExpenseDao
import com.example.app_finanzas_presencial.data.dao.UserDao
import com.example.app_finanzas_presencial.data.model.User
import com.example.app_finanzas_presencial.data.model.Budget
import com.example.app_finanzas_presencial.data.model.Expense
import com.example.app_finanzas_presencial.data.model.SharedExpense

/**
 * AppDatabase - clase principal de la base de datos ROOM
 *
 * Clase mas importante de toda la capa de datos
 * Es el punto de entrada unico para acceder a la base de datos.
 * */

@Database( //@ es una anotación
    entities = [User::class, Expense::class, Budget::class, SharedExpense::class],
    version = 1,
    exportSchema = false
)

@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao() : UserDao
    abstract fun expenseDao() : ExpenseDao
    abstract fun busgetDao() : BudgetDao
    abstract fun sharedExpenseDao() : SharedExpenseDao

    //val inmutables var mutables
    companion object{
        @Volatile
        private var INSTANCE : AppDatabase? = null

        fun getDatabase(context: Context) : AppDatabase{
            return INSTANCE ?:synchronized(this){
                //ese operador elvis es como un iff ternario si no es A sera B
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "finance_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }

}

