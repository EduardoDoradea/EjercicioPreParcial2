package com.example.ejerciciopreparcial2.Data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.ejerciciopreparcial2.Data.Entities.Proyectos
import kotlinx.coroutines.flow.Flow

@Dao
interface ProyectoDAO {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProyecto(proyecto: Proyectos)

    @Query("SELECT * FROM Proyecto WHERE nombre LIKE '%' || :nombreBuscar || '%'")
    fun getProyectoString(nombreBuscar: String): Flow<List<Proyectos>>

    @Query("SELECT * FROM Proyecto WHERE nombre =:nombreBuscar")
    fun buscarConsulta(nombreBuscar: String): Flow<List<Proyectos>>

    @Query("SELECT * FROM Proyecto WHERE id =:proyectoId")
    fun getProyectoPorId(proyectoId: Int): Flow<List<Proyectos>>
}