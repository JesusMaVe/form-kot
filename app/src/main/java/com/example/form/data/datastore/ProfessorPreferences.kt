package com.example.form.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.form.data.model.Professor
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "professor_preferences")

class ProfessorPreferences(context: Context) {

    private val dataStore = context.dataStore

    private val professorsListKey = stringPreferencesKey("professors_list")

    val professorsFlow: Flow<List<Professor>> = dataStore.data.map { preferences ->
        preferences[professorsListKey]?.let { json ->
            Json.decodeFromString<List<Professor>>(json)
        } ?: emptyList()
    }

    suspend fun saveProfessors(professors: List<Professor>) {
        val json = Json.encodeToString(professors)
        dataStore.edit { preferences ->
            preferences[professorsListKey] = json
        }
    }

    suspend fun getProfessors(): List<Professor> {
        return professorsFlow.first()
    }
}
