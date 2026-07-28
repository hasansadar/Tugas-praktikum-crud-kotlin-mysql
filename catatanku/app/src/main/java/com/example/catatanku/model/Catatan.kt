package com.example.catatanku.model

import com.google.gson.annotations.SerializedName

data class Catatan(
    @SerializedName("id") val id: Int,
    @SerializedName("judul") val judul: String,
    @SerializedName("isi") val isi: String,
    @SerializedName("tanggal") val tanggal: String,
    @SerializedName("status") val status: String
)

// Response untuk list data (read.php)
data class CatatanListResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: List<Catatan>?
)

// Response untuk satu data (read_single.php)
data class CatatanSingleResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("data") val data: Catatan?
)

// Response umum untuk create/update/delete
data class SimpleResponse(
    @SerializedName("success") val success: Boolean,
    @SerializedName("message") val message: String,
    @SerializedName("id") val id: Int? = null
)
