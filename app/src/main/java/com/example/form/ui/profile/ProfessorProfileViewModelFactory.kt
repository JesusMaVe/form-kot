package com.example.form.ui.profile

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ProfessorProfileViewModelFactory(
    private val application: Application,
    private val professorId: String? = null
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfessorProfileViewModel::class.java)) {
            return ProfessorProfileViewModel(application, professorId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
