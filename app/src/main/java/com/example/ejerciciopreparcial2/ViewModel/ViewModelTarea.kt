package com.example.ejerciciopreparcial2.ViewModel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.ejerciciopreparcial2.Data.Entities.Proyectos
import com.example.ejerciciopreparcial2.Data.Entities.Tareas
import com.example.ejerciciopreparcial2.Data.TareaDAO
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch


class ViewModelTarea(private val dao: TareaDAO) : ViewModel() {

    fun agregarTarea(proyectoID: Int, tituloNuevo: String) {
        viewModelScope.launch {
            dao.insertTarea(Tareas(proyectoId = proyectoID, titulo = tituloNuevo))
        }
    }

    fun actualizarRealizado(esRealizado: Boolean, proyectoId: Int) {
        viewModelScope.launch {
            dao.updateCampo(proyectoId, esRealizado)
        }
    }

    fun obtenerProyecto(proyectoId: Int): Flow<List<Tareas>> {
        return dao.getProyectoPorId(proyectoId)
    }

}

class ViewModelTareaFactory(private val dao: TareaDAO) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ViewModelTarea::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ViewModelTarea(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}