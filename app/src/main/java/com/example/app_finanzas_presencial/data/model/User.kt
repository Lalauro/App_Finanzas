package com.example.app_finanzas_presencial.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * User va a ser la entidad que representa un Usuario en la base de datos
 *
 * @Entity =Anotación de room que marce esta clase como una TABLA en SQLite
 * tableName= Nombre que tendrá la tabla en la base de datos
 */

@Entity(tableName = "users")
data class User(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name : String,
    val email: String,
    val passwordHash: String,
    val createAt: Long = System.currentTimeMillis()
)
