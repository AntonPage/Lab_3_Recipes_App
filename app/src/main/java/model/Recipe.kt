package com.example.recipesapp.model

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val ingredients: String,
    val instructions: String,
    val cookingTime: Int,
    val emoji: String = "🍳"
)