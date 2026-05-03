package com.example.lab07

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reparaciones")
data class Reparacion(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dispositivo: String,
    val servicio: String,
    val descripcion: String,
    val fecha: String,
    val hora: String
)