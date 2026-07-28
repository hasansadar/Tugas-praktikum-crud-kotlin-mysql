package com.example.catatanku.network

import com.example.catatanku.model.CatatanListResponse
import com.example.catatanku.model.CatatanSingleResponse
import com.example.catatanku.model.SimpleResponse
import retrofit2.Response
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    // Ambil semua data catatan
    @GET("read.php")
    suspend fun getAllCatatan(): Response<CatatanListResponse>

    // Ambil satu data catatan berdasarkan id (untuk form edit)
    @GET("read_single.php")
    suspend fun getCatatanById(@Query("id") id: Int): Response<CatatanSingleResponse>

    // Tambah data baru
    @FormUrlEncoded
    @POST("create.php")
    suspend fun createCatatan(
        @Field("judul") judul: String,
        @Field("isi") isi: String,
        @Field("tanggal") tanggal: String,
        @Field("status") status: String
    ): Response<SimpleResponse>

    // Update data
    @FormUrlEncoded
    @POST("update.php")
    suspend fun updateCatatan(
        @Field("id") id: Int,
        @Field("judul") judul: String,
        @Field("isi") isi: String,
        @Field("tanggal") tanggal: String,
        @Field("status") status: String
    ): Response<SimpleResponse>

    // Hapus data
    @FormUrlEncoded
    @POST("delete.php")
    suspend fun deleteCatatan(
        @Field("id") id: Int
    ): Response<SimpleResponse>
}
