package com.example.front_proa_percepta.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// UM unico DataStore para o app inteiro. Uso: context.perceptaDataStore
val Context.perceptaDataStore: DataStore<Preferences> by preferencesDataStore(name = "percepta")

object UserPreferences {
    val PRIMEIRA_VEZ_CONCLUIDA = booleanPreferencesKey("primeira_vez_concluida")
    val TEMA_ESCURO = booleanPreferencesKey("tema_escuro")
    val ULTIMA_ANALISE_ID = stringPreferencesKey("ultima_analise_id")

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

    fun getUltimaAnaliseId(context: Context): Flow<String?> {
        return context.perceptaDataStore.data.map { prefs ->
            prefs[ULTIMA_ANALISE_ID]
        }
    }

    suspend fun setUltimaAnaliseId(context: Context, analiseId: String) {
        context.perceptaDataStore.edit { prefs ->
            prefs[ULTIMA_ANALISE_ID] = analiseId
        }
    }
}

object CacheAnalise {
    var ultimoResultado: com.example.front_proa_percepta.data.model.ResultadoAnalise? = null
}
