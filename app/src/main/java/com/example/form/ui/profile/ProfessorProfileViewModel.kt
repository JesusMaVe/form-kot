package com.example.form.ui.profile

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

class ProfessorProfileViewModel(
    application: Application,
    private val professorId: String? = null
) : AndroidViewModel(application) {

    private val repository = ProfessorRepository(ProfessorPreferences(application))

    var professor by mutableStateOf<Professor?>(null)
        private set

    var isLoading by mutableStateOf(true)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        loadProfessor()
    }

    fun loadProfessor() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            repository.professorsFlow
                .catch { e ->
                    errorMessage = "Error loading professor data: ${e.message}"
                    isLoading = false
                }
                .collect { professors ->
                    professor = if (professorId != null) {
                        professors.find { it.id == professorId }
                    } else {
                        professors.firstOrNull()
                    }
                    isLoading = false
                }
        }
    }
}
