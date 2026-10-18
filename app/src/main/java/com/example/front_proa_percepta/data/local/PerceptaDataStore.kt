package com.example.front_proa_percepta.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore

// UM unico DataStore para o app inteiro. Uso: context.perceptaDataStore
// Cada tela define as proprias chaves dentro da sua pasta, por exemplo:
//   private val ACEITOU_TERMO = booleanPreferencesKey("aceitou_termo")
val Context.perceptaDataStore: DataStore<Preferences> by preferencesDataStore(name = "percepta")
