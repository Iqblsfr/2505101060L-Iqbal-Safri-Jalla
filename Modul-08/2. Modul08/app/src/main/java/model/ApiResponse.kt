package com.example.modul_08.model

data class ApiResponse(
    val message: String,
    val data: List<Student>? = null
)