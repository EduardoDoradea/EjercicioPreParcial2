package com.example.ejerciciopreparcial2.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ejerciciopreparcial2.Data.Entities.Proyectos
import com.example.ejerciciopreparcial2.Data.ProyectoDAO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class ViewModelProyecto(private val dao: ProyectoDAO) : ViewModel() {

    fun agregarProyecto(nombreNuevo: String, descripcionNueva: String) {
        viewModelScope.launch {
            dao.insertProyecto(Proyectos(nombre = nombreNuevo, descripcion = descripcionNueva))
        }
    }

    private val _proyectoString = MutableStateFlow("")

    val proyectoTitulos: StateFlow<List<Proyectos>> = _proyectoString
        .flatMapLatest {
            dao.getProyectoString(it)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun consultaProyectoTitulo(proyectoString: String) {
        _proyectoString.value = proyectoString
    }

    fun consultaProyectoPorId(proyectoId: Int) =
        dao.getProyectoPorId(proyectoId)

}

class ViewModelProyectoFactory(private val dao: ProyectoDAO) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ViewModelProyecto::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ViewModelProyecto(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}