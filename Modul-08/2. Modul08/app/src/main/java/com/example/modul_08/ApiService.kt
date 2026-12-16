package com.example.modul_08

import com.example.modul_08.model.ApiResponse
import com.example.modul_08.model.Student
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {

    @GET("api/students")
    fun getData(): Call<ApiResponse>

    @POST("api/students")
    fun sendData(@Body student: Student): Call<ApiResponse>

    @PUT("api/students/{id}")
    fun updateData(
        @Path("id") id: Int,
        @Body student: Student
    ): Call<ApiResponse>

    @DELETE("api/students/{id}")
    fun deleteData(@Path("id") id: Int): Call<ApiResponse>
}