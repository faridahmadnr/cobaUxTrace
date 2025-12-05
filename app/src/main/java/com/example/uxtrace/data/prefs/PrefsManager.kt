package com.example.uxtrace.data.prefs

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Create DataStore instance
val Context.dataStore by preferencesDataStore("user_prefs")

class PrefsManager(private val context: Context) {

    companion object {
        private val KEY_EMAIL = stringPreferencesKey("EMAIL")
        private val KEY_IS_LOGGED_IN = booleanPreferencesKey("IS_LOGGED_IN")
    }

    // Save user data
    suspend fun saveUser(email: String) {
        context.dataStore.edit { prefs ->
            prefs[KEY_EMAIL] = email
            prefs[KEY_IS_LOGGED_IN] = true
        }
    }

    // Clear user data
    suspend fun logout() {
        context.dataStore.edit { prefs ->
            prefs.clear()
        }
    }

    // Read saved email from DataStore
    val userEmail: Flow<String?> = context.dataStore.data
        .map { prefs -> prefs[KEY_EMAIL] }

    // Check if user is logged in
    val isLoggedIn: Flow<Boolean> = context.dataStore.data
        .map { prefs -> prefs[KEY_IS_LOGGED_IN] ?: false }
}