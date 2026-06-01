package com.example.ejerciciopreparcial2.Data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ejerciciopreparcial2.Data.Entities.Proyectos
import com.example.ejerciciopreparcial2.Data.Entities.Tareas

@Database(
    entities = [
        Proyectos::class,
        Tareas::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun proyectoDao(): ProyectoDAO
    abstract fun tareaDao(): TareaDAO

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "proyecto_db"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}