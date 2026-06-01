package com.example.ejerciciopreparcial2.Navigation

import androidx.compose.runtime.Composable
import kotlinx.serialization.Serializable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.ejerciciopreparcial2.View.AgregarProyecto
import com.example.ejerciciopreparcial2.View.DetalleProyecto
import com.example.ejerciciopreparcial2.View.ProyectoLista
import com.example.ejerciciopreparcial2.ViewModel.ViewModelProyecto
import com.example.ejerciciopreparcial2.ViewModel.ViewModelTarea

@Serializable
object RutaFormulario

@Serializable
object RutaLista

@Serializable
data class RutaDetalle(val id: Int)

@Composable
fun Nav(viewModelProyecto: ViewModelProyecto, viewModelTarea: ViewModelTarea){
    val navController = rememberNavController()

    NavHost(navController, startDestination = RutaLista) {
        composable<RutaLista>{
            ProyectoLista(navController, viewModelProyecto)
        }

        composable<RutaFormulario>{
            AgregarProyecto(navController, viewModelProyecto)
        }

        composable<RutaDetalle> { backStackEntry ->
            val detalle: RutaDetalle = backStackEntry.toRoute()
            DetalleProyecto(
                navController = navController,
                viewModelProyecto = viewModelProyecto,
                viewModelTarea = viewModelTarea,
                proyectoId = detalle.id
            )
        }
    }
}
