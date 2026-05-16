package com.example.form.ui.list

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.form.data.datastore.ProfessorPreferences
import com.example.form.data.model.Professor
import com.example.form.data.repository.ProfessorRepository
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class ProfessorListViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProfessorRepository(ProfessorPreferences(application))

    var professors by mutableStateOf<List<Professor>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    init {
        loadProfessors()
    }

    fun loadProfessors() {
        viewModelScope.launch {
            isLoading = true
            repository.professorsFlow
                .catch { e ->
                    isLoading = false
                }
                .collect { list ->
                    professors = list
                    isLoading = false
                }
        }
    }

    fun deleteProfessor(id: String) {
        viewModelScope.launch {
            repository.deleteProfessor(id)
        }
    }
}
