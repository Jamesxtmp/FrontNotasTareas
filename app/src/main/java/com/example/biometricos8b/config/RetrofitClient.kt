package com.example.biometricos8b.config

import com.example.biometricos8b.api.ApiService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // En Android, "10.0.2.2" es el alias para el localhost de tu PC cuando usas el emulador.
    // Si usas un dispositivo físico, debes poner la dirección IP local de tu PC (ej: 192.168.1.X).
    private const val BASE_URL = "http://192.168.3.22:3000/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}