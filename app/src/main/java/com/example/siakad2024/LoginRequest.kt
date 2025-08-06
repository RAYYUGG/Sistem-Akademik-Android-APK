package com.example.siakad2024

import com.google.gson.annotations.SerializedName

data class LoginRequest(
    @SerializedName("nim") val nim: String,
    @SerializedName("password") val password: String
)