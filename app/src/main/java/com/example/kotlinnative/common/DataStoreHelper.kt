package com.example.kotlinnative.common

import androidx.datastore.preferences.core.*
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "local_store")

object DataStoreHelper {
    private lateinit var appContext: Context

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    // Save generic
    suspend fun <T> saveData(key: String, value: T) {
        appContext.dataStore.edit { prefs ->
            when (value) {
                is String -> prefs[stringPreferencesKey(key)] = value
                is Int -> prefs[intPreferencesKey(key)] = value
                is Boolean -> prefs[booleanPreferencesKey(key)] = value
                is Float -> prefs[floatPreferencesKey(key)] = value
                is Long -> prefs[longPreferencesKey(key)] = value
                is Double -> prefs[stringPreferencesKey(key)] = value.toString() // save as string
                else -> throw IllegalArgumentException("Unsupported type: ${value!!::class}")
            }
        }
    }

    // Get generic
    @Suppress("UNCHECKED_CAST")
    fun <T> getData(key: String, defaultValue: T): Flow<T> {
        return appContext.dataStore.data.map { prefs ->
            when (defaultValue) {
                is String -> prefs[stringPreferencesKey(key)] as? T ?: defaultValue
                is Int -> prefs[intPreferencesKey(key)] as? T ?: defaultValue
                is Boolean -> prefs[booleanPreferencesKey(key)] as? T ?: defaultValue
                is Float -> prefs[floatPreferencesKey(key)] as? T ?: defaultValue
                is Long -> prefs[longPreferencesKey(key)] as? T ?: defaultValue
                is Double -> prefs[stringPreferencesKey(key)]?.toDouble() as? T ?: defaultValue
                else -> throw IllegalArgumentException("Unsupported type")
            }
        }
    }

    suspend fun <T> getDataOnce(key: String, defaultValue: T): T {
        return getData(key, defaultValue).first()
    }
}