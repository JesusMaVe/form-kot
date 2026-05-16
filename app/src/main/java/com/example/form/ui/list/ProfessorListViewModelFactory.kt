package com.example.form.ui.list

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class ProfessorListViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfessorListViewModel::class.java)) {
            return ProfessorListViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
