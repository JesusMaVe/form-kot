package com.example.form.ui.register

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.form.data.datastore.ProfessorPreferences
import com.example.form.data.model.Professor
import com.example.form.data.repository.ProfessorRepository
import kotlinx.coroutines.launch

class ProfessorRegisterViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = ProfessorRepository(ProfessorPreferences(application))

    var name by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var phone by mutableStateOf("")
        private set
    var center by mutableStateOf("")
        private set
    var department by mutableStateOf("")
        private set

    var nameError by mutableStateOf<String?>(null)
        private set
    var emailError by mutableStateOf<String?>(null)
        private set
    var phoneError by mutableStateOf<String?>(null)
        private set

    var saveSuccess by mutableStateOf(false)
        private set

    var isLoading by mutableStateOf(false)
        private set

    val isFormValid: Boolean
        get() = name.isNotBlank() &&
                email.isNotBlank() && email.contains("@") &&
                phone.isNotBlank() &&
                center.isNotBlank() &&
                department.isNotBlank()

    fun onNameChange(value: String) {
        name = value
        if (value.isBlank()) nameError = "Name is required" else nameError = null
    }

    fun onEmailChange(value: String) {
        email = value
        if (value.isBlank()) {
            emailError = "Email is required"
        } else if (!value.contains("@")) {
            emailError = "Invalid email format"
        } else {
            emailError = null
        }
    }

    fun onPhoneChange(value: String) {
        phone = value
        if (value.isBlank()) {
            phoneError = "Phone is required"
        } else {
            phoneError = null
        }
    }

    fun onCenterChange(value: String) {
        center = value
    }

    fun onDepartmentChange(value: String) {
        department = value
    }

    fun prefill(professor: Professor) {
        name = professor.name
        email = professor.email
        phone = professor.phone
        center = professor.center
        department = professor.department
    }

    fun saveProfessor() {
        if (!isFormValid) return
        viewModelScope.launch {
            isLoading = true
            try {
                val professor = Professor(
                    id = "",
                    name = name,
                    email = email,
                    phone = phone,
                    center = center,
                    department = department
                )
                repository.saveProfessor(professor)
                saveSuccess = true
            } catch (e: Exception) {
                saveSuccess = false
            } finally {
                isLoading = false
            }
        }
    }

    fun resetSaveSuccess() {
        saveSuccess = false
    }
}
