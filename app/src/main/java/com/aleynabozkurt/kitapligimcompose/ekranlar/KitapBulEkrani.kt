package com.aleynabozkurt.kitapligimcompose.ekranlar

import androidx.compose.runtime.*
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*

@Composable
fun KitapBulEkrani() {
    var kitap by remember { mutableStateOf("") }
    var sonuc by remember { mutableStateOf("") }

    Column {
        Text("Kitap Bul")
        TextField(kitap, { kitap = it })
        Button(onClick = {
            sonuc = "Aranan kitap: $kitap"
        }) {
            Text("Ara")
        }
        Text(sonuc)
    }
}
