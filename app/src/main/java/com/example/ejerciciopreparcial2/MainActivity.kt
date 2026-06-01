package com.example.ejerciciopreparcial2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ejerciciopreparcial2.Data.AppDatabase
import com.example.ejerciciopreparcial2.Navigation.Nav
import com.example.ejerciciopreparcial2.ViewModel.ViewModelProyecto
import com.example.ejerciciopreparcial2.ViewModel.ViewModelProyectoFactory
import com.example.ejerciciopreparcial2.ViewModel.ViewModelTarea
import com.example.ejerciciopreparcial2.ViewModel.ViewModelTareaFactory
import com.example.ejerciciopreparcial2.ui.theme.EjercicioPreParcial2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EjercicioPreParcial2Theme {
                val baseDeDatos = AppDatabase.getDatabase(applicationContext)

                // ViewModel Libros
                val proyectoDao = baseDeDatos.proyectoDao()
                val proyectoFactory = ViewModelProyectoFactory(proyectoDao)
                val proyectoVm: ViewModelProyecto = viewModel(factory = proyectoFactory)

                // ViewModel Notas
                val tareaDao = baseDeDatos.tareaDao()
                val tareaFactory = ViewModelTareaFactory(tareaDao)
                val tareaVm: ViewModelTarea = viewModel(factory = tareaFactory)

                // Navegación
                Nav(viewModelProyecto = proyectoVm, viewModelTarea = tareaVm)
            }
        }
    }
}
