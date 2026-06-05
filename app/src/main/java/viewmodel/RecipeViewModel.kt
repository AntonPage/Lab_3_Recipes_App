package com.example.recipesapp.viewmodel

import androidx.lifecycle.ViewModel
import com.example.recipesapp.model.Recipe
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class RecipeViewModel : ViewModel() {

    private val _recipes = MutableStateFlow(
        listOf(
            Recipe(1, "Паста Карбонара", "Італійська класика",
                "Паста, яйця, бекон, пармезан", "Зварити пасту...", 25, "🍝"),
            Recipe(2, "Цезар із курицею", "Легкий салат",
                "Курка, салат, сухарики, соус", "Приготувати курку...", 15, "🥗"),
            Recipe(3, "Шоколадний торт", "Десерт",
                "Борошно, какао, яйця, цукор", "Змішати інгредієнти...", 60, "🎂")
        )
    )
    val recipes: StateFlow<List<Recipe>> = _recipes.asStateFlow()

    private var nextId = 4

    fun addRecipe(name: String, ingredients: String,
                  instructions: String, cookingTime: Int) {
        val recipe = Recipe(
            id = nextId++,
            name = name,
            description = "",
            ingredients = ingredients,
            instructions = instructions,
            cookingTime = cookingTime
        )
        _recipes.value = _recipes.value + recipe
    }

    fun updateRecipe(id: Int, name: String, ingredients: String,
                     instructions: String, cookingTime: Int) {
        _recipes.value = _recipes.value.map { recipe ->
            if (recipe.id == id)
                recipe.copy(name = name, ingredients = ingredients,
                    instructions = instructions, cookingTime = cookingTime)
            else recipe
        }
    }

    fun deleteRecipe(id: Int) {
        _recipes.value = _recipes.value.filter { it.id != id }
    }

    fun getRecipeById(id: Int): Recipe? =
        _recipes.value.find { it.id == id }
}