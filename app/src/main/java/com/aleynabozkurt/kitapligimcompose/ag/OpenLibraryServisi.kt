package com.aleynabozkurt.kitapligimcompose.ag

import retrofit2.http.GET
import retrofit2.http.Query
import kotlinx.serialization.Serializable

@Serializable
data class KitapSonucu(val title: String)

@Serializable
data class AramaYaniti(val docs: List<KitapSonucu>)

interface OpenLibraryServisi {
    @GET("search.json")
    suspend fun ara(@Query("q") kelime: String): AramaYaniti
}
