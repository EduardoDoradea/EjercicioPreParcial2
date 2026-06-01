package com.example.ejerciciopreparcial2.Data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ejerciciopreparcial2.Data.Entities.Tareas
import kotlinx.coroutines.flow.Flow

@Dao
interface TareaDAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTarea(tarea: Tareas)

    @Query("UPDATE Tarea SET realizado =:esRealizado WHERE proyectoId =:proyectoId")
    suspend fun updateCampo(proyectoId: Int, esRealizado: Boolean)

    @Query("SELECT * FROM Tarea WHERE proyectoId =:proyectoId ORDER BY fechaCreacion DESC")
    fun getProyectoPorId(proyectoId: Int): Flow<List<Tareas>>
}