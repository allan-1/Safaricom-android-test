package com.allanmaina.safusers.data.local.prefs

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

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "import_prefs")

/**
 * Persists the one-time import completion flag via Jetpack DataStore.
 * Once [markImportComplete] is called, [isImportComplete] will emit true on
 * every subsequent launch, preventing redundant network calls.
 */
@Singleton
class ImportPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val importCompletedKey = booleanPreferencesKey("import_completed")

    val isImportComplete: Flow<Boolean> = context.dataStore.data
        .map { prefs -> prefs[importCompletedKey] ?: false }

    suspend fun markImportComplete() {
        context.dataStore.edit { prefs ->
            prefs[importCompletedKey] = true
        }
    }

    /** Used in tests / debug to force a re-import. */
    suspend fun resetImport() {
        context.dataStore.edit { prefs ->
            prefs[importCompletedKey] = false
        }
    }
}
