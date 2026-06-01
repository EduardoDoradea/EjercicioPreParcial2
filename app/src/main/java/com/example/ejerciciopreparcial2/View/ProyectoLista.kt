package com.example.ejerciciopreparcial2.View

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.ejerciciopreparcial2.Navigation.RutaDetalle
import com.example.ejerciciopreparcial2.Navigation.RutaFormulario
import com.example.ejerciciopreparcial2.ViewModel.ViewModelProyecto

@Composable
fun ProyectoLista(navController: NavController, viewModelProyecto: ViewModelProyecto) {
    var proyectoBuscar by remember { mutableStateOf("") }

    val proyectos by viewModelProyecto.proyectoTitulos.collectAsState()

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        containerColor = Color.DarkGray
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
        ) {
            OutlinedTextField(
                value = proyectoBuscar,
                onValueChange = {
                    proyectoBuscar = it
                    viewModelProyecto.consultaProyectoTitulo(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.25f)),
                placeholder = {
                    Text(
                        text = "Buscar Proyectos...",
                        color = Color.White
                    )
                }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate(RutaFormulario) }
            ) {
                Text("Agregar un nuevo Proyecto")
            }

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.White.copy(alpha = 0.25f))
            ) {
                items(proyectos) { proyecto ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navController.navigate(RutaDetalle(proyecto.id))
                            }
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = proyecto.nombre,
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = proyecto.descripcion,
                            color = Color.White.copy(alpha = 0.7f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}