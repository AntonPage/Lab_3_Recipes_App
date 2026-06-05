package com.example.recipesapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.recipesapp.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    recipeId: Int,
    viewModel: RecipeViewModel,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    val existing = if (recipeId != -1) viewModel.getRecipeById(recipeId) else null

    var name by remember { mutableStateOf(existing?.name ?: "") }
    var ingredients by remember { mutableStateOf(existing?.ingredients ?: "") }
    var instructions by remember { mutableStateOf(existing?.instructions ?: "") }
    var cookingTime by remember { mutableStateOf(existing?.cookingTime?.toString() ?: "") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Новий рецепт", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E8C),
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(value = name, onValueChange = { name = it },
                label = { Text("Назва рецепту") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = ingredients, onValueChange = { ingredients = it },
                label = { Text("Інгредієнти") }, modifier = Modifier.fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = instructions, onValueChange = { instructions = it },
                label = { Text("Інструкції") }, modifier = Modifier.fillMaxWidth(),
                minLines = 3)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(value = cookingTime, onValueChange = { cookingTime = it },
                label = { Text("Час приготування (хв)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
            Spacer(Modifier.height(16.dp))
            Button(
                onClick = {
                    val time = cookingTime.toIntOrNull() ?: 0
                    if (recipeId != -1)
                        viewModel.updateRecipe(recipeId, name, ingredients, instructions, time)
                    else
                        viewModel.addRecipe(name, ingredients, instructions, time)
                    onSave()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E8C))
            ) { Text("Зберегти") }
            Spacer(Modifier.height(8.dp))
            OutlinedButton(onClick = onCancel, modifier = Modifier.fillMaxWidth()) {
                Text("Скасувати")
            }
        }
    }
}