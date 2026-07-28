package com.example.catatanku.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {

    // PENTING - PILIH SALAH SATU SESUAI CARA TESTING KAMU:
    //
    // JIKA PAKAI EMULATOR:
    // private const val BASE_URL = "http://10.0.2.2/tugas_praktikum/api/"
    //
    // JIKA PAKAI HP ASLI (harus 1 WiFi yang sama dengan laptop):
    // Ganti 192.168.1.10 dengan IP address laptop kamu (cek pakai "ipconfig" di CMD)
    // Sesuaikan juga "tugas_praktikum" dengan nama folder project di www/htdocs
    private const val BASE_URL = "http://192.168.1.24/tugas-praktikum/api/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
