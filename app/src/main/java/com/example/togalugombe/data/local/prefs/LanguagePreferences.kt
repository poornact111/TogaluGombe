package com.example.togalugombe.data.local.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Singleton
class LanguagePreferences @Inject constructor(@ApplicationContext context: Context) {
    private val dataStore = context.dataStore

    val isKannada: Flow<Boolean> = dataStore.data.map { preferences ->
        preferences[IS_KANNADA] ?: false
    }

    suspend fun setKannada(isKannada: Boolean) {
        dataStore.edit { preferences ->
            preferences[IS_KANNADA] = isKannada
        }
    }

    companion object {
        private val IS_KANNADA = booleanPreferencesKey("is_kannada")
    }
}
