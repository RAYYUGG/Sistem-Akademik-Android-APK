package com.example.siakad2024

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface Api {
    @GET("jadwal")
    fun getJadwal(): Call<List<JadwalResponse>>

    @POST("Auth/login")
    fun login(@Body loginRequest: LoginRequest): Call<LoginResponse>
}