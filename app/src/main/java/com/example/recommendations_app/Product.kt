package com.example.recommendations_app

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Product(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val type: String,
    val description: String,
    val ingredients: String,
    val img: String,
    val highlights: String
)
