package com.example.front_proa_percepta.data.local

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import com.example.front_proa_percepta.data.utils.RegistroOfensiva
import com.example.front_proa_percepta.data.utils.registrarDia
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import java.time.LocalDate

class OfensivaRepository(context: Context) {

    private val dataStore = context.applicationContext.perceptaDataStore

    val registro: Flow<RegistroOfensiva> = dataStore.data
        .catch { erro ->
            // Arquivo ilegivel: trata como "sem dados" em vez de derrubar o app.
            if (erro is IOException) emit(emptyPreferences()) else throw erro
        }
        .map { it.paraRegistro() }

    suspend fun registrarConclusao(hoje: LocalDate = LocalDate.now()) {
        dataStore.edit { prefs ->
            val novo = registrarDia(prefs.paraRegistro(), hoje)
            prefs[PRIMEIRO_DIA] = novo.primeiroDia!!.toEpochDay()
            prefs[ULTIMO_DIA] = novo.ultimoDia!!.toEpochDay()
            prefs[MAIOR] = novo.maior
        }
    }

    private fun Preferences.paraRegistro() = RegistroOfensiva(
        primeiroDia = this[PRIMEIRO_DIA]?.let(LocalDate::ofEpochDay),
        ultimoDia = this[ULTIMO_DIA]?.let(LocalDate::ofEpochDay),
        maior = this[MAIOR] ?: 0
    )

    private companion object {
        val PRIMEIRO_DIA = longPreferencesKey("ofensiva_primeiro_dia")
        val ULTIMO_DIA = longPreferencesKey("ofensiva_ultimo_dia")
        val MAIOR = intPreferencesKey("ofensiva_maior")
    }
}
