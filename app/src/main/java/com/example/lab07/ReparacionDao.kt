package com.example.lab07

import androidx.room.*

@Dao
interface ReparacionDao {
    @Insert
    suspend fun insert(reparacion: Reparacion)

    @Query("SELECT * FROM reparaciones ORDER BY id DESC")
    suspend fun getAll(): List<Reparacion>

    @Delete
    suspend fun delete(reparacion: Reparacion)

    @Update
    suspend fun update(reparacion: Reparacion)
}