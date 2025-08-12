package br.com.victorino.androidsessionscompose.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

object PreferencesKeys {
    val ONBOARDING_SEEN = booleanPreferencesKey("onboarding_seen")
}

val Context.dataStore by preferencesDataStore(name = "app_prefs")

suspend fun hasSeenOnboarding(context: Context): Boolean {
    val prefs = context.dataStore.data.first()
    return prefs[PreferencesKeys.ONBOARDING_SEEN] == true
}

suspend fun setOnboardingSeen(context: Context) {
    context.dataStore.edit { prefs ->
        prefs[PreferencesKeys.ONBOARDING_SEEN] = true
    }
}
