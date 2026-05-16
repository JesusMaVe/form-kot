package com.example.form.data.repository

import com.example.form.data.datastore.ProfessorPreferences
import com.example.form.data.model.Professor
import kotlinx.coroutines.flow.Flow

class ProfessorRepository(private val preferences: ProfessorPreferences) {

    val professorsFlow: Flow<List<Professor>> = preferences.professorsFlow

    suspend fun saveProfessor(professor: Professor) {
        val current = preferences.getProfessors().toMutableList()
        val existingIndex = current.indexOfFirst { it.id == professor.id }
        if (existingIndex >= 0) {
            current[existingIndex] = professor
        } else {
            current.add(professor)
        }
        preferences.saveProfessors(current)
    }

    suspend fun deleteProfessor(id: String) {
        val current = preferences.getProfessors().filter { it.id != id }
        preferences.saveProfessors(current)
    }

    suspend fun getProfessorById(id: String): Professor? {
        return preferences.getProfessors().find { it.id == id }
    }
}
