package com.example.flagers.data

import android.content.Context
import android.util.Log
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class CountryRepository(private val context: Context? = null) {

    private var cachedCountries: List<Country> = emptyList()

    fun getCountries(): List<Country> {
        if (cachedCountries.isNotEmpty()) {
            return cachedCountries
        }

        if (context == null) {
            Log.e("CountryRepository", "Context is null, cannot load countries from assets")
            return emptyList()
        }

        return try {
            val jsonString = context.assets.open("countries.json").bufferedReader().use { it.readText() }
            val listType = object : TypeToken<List<Country>>() {}.type
            val countries: List<Country> = Gson().fromJson(jsonString, listType)
            cachedCountries = countries
            countries
        } catch (e: Exception) {
            Log.e("CountryRepository", "Failed loading countries from assets JSON", e)
            emptyList()
        }
    }

    suspend fun getRandomCountry(): Country? {
        val countries = getCountries()
        return if (countries.isNotEmpty()) countries.random() else null
    }

    suspend fun getDailyCountry(seedDate: String): Country? {
        val countries = getCountries()
        if (countries.isEmpty()) return null

        val sortedCountries = countries.sortedBy { it.name }
        
        val seed = kotlin.math.abs(seedDate.hashCode())
        
        val dailyIndex = seed % sortedCountries.size
        
        return sortedCountries[dailyIndex]
    }
}
