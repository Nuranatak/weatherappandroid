package com.nuranatak.weatherapp.data.repository

import com.nuranatak.weatherapp.BuildConfig
import com.nuranatak.weatherapp.data.api.WeatherApi
import com.nuranatak.weatherapp.data.model.WeatherResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WeatherRepository @Inject constructor(
    private val weatherApi: WeatherApi
) {
    suspend fun getCurrentWeather(cityName: String): Result<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                android.util.Log.d("WeatherRepository", "API Key: ${BuildConfig.OPENWEATHER_API_KEY}")
                android.util.Log.d("WeatherRepository", "Searching weather for: $cityName")
                
                val response = weatherApi.getCurrentWeather(
                    cityName = cityName,
                    apiKey = BuildConfig.OPENWEATHER_API_KEY
                )
                Result.success(response)
            } catch (e: Exception) {
                android.util.Log.e("WeatherRepository", "Error: ${e.message}", e)
                Result.failure(e)
            }
        }
    }
}
