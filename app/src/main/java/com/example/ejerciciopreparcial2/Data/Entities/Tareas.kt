package com.example.ejerciciopreparcial2.Data.Entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "Tarea",
    foreignKeys = [
        ForeignKey(
            entity = Proyectos::class,
            parentColumns = ["id"],
            childColumns = ["proyectoId"],
            //Se recomienda restrict en lugar de cascade
            onDelete = ForeignKey.Companion.CASCADE
        )
    ],
    indices = [Index("proyectoId")]
    //indices = [Index(value = ["categoryId", "userId"])]
)

data class Tareas(
    @PrimaryKey(autoGenerate = true)
    val tareaId: Int = 0,
    val proyectoId: Int,
    val titulo: String,
    val realizado: Boolean = false,
    val fechaCreacion: Long = System.currentTimeMillis()
)
