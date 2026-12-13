package com.example.task2

import java.io.Serializable

data class Movie(
    val title: String,
    val year: Int,
    val rating: Double,
    val image: String,
    val description: String,
    val genres: List<String> = emptyList()
) : Serializable
