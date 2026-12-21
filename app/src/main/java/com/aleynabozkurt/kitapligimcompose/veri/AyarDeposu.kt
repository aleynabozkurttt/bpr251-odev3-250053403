package com.aleynabozkurt.kitapligimcompose.veri

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore("ayarlar")

class AyarDeposu(val context: Context) {
    val anahtar = stringPreferencesKey("tur")
    val tur = context.dataStore.data.map {
        it[anahtar] ?: "Tümü"
    }

    suspend fun kaydet(tur: String) {
        context.dataStore.edit { it[anahtar] = tur }
    }
}
