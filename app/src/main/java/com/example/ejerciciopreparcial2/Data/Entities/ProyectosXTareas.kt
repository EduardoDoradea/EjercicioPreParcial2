package com.example.ejerciciopreparcial2.Data.Entities

import androidx.room.Embedded
import androidx.room.Relation
import com.example.ejerciciopreparcial2.Data.Entities.Tareas

data class ProyectosXTareas (
    @Embedded val proyecto: Proyectos,
    @Relation(
        parentColumn = "id",
        entityColumn = "proyectoId"
    )
    val tareas: List<Tareas>
)