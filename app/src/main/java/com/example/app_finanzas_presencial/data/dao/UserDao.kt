package com.example.app_finanzas_presencial.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.app_finanzas_presencial.data.model.User
import kotlinx.coroutines.flow.Flow

/**
 * DAO: Data Access Object
 * Trae lo que ya tenemos en las otras clases, sobre la tabla users
 * Implementa los metodos que necesitemos
 */

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: User): Long

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1 ")
    suspend fun getUserByEmail(email: String): User? //el usuario puede ser nulo?

    @Query("SELECT * FROM users WHERE id = :userId")
    fun getUserById(userId: Long) : Flow<User?>

    @Update
    suspend fun update(user : User)

    @Delete
    suspend fun delete(user : User)
}