package com.example.front_proa_percepta.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// UM unico DataStore para o app inteiro. Uso: context.perceptaDataStore
val Context.perceptaDataStore: DataStore<Preferences> by preferencesDataStore(name = "percepta")

object UserPreferences {
    val PRIMEIRA_VEZ_CONCLUIDA = booleanPreferencesKey("primeira_vez_concluida")
    val TEMA_ESCURO = booleanPreferencesKey("tema_escuro")

    fun isPrimeiraVezConcluida(context: Context): Flow<Boolean> {
        return context.perceptaDataStore.data.map { prefs ->
            prefs[PRIMEIRA_VEZ_CONCLUIDA] ?: false
        }
    }

    suspend fun setPrimeiraVezConcluida(context: Context, concluida: Boolean = true) {
        context.perceptaDataStore.edit { prefs ->
            prefs[PRIMEIRA_VEZ_CONCLUIDA] = concluida
        }
    }

    fun isTemaEscuro(context: Context): Flow<Boolean> {
        return context.perceptaDataStore.data.map { prefs ->
            prefs[TEMA_ESCURO] ?: false
        }
    }

    suspend fun setTemaEscuro(context: Context, escuro: Boolean) {
        context.perceptaDataStore.edit { prefs ->
            prefs[TEMA_ESCURO] = escuro
        }
    }
}
