package com.example.recipesapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.recipesapp.model.Recipe
import com.example.recipesapp.viewmodel.RecipeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipesListScreen(
    viewModel: RecipeViewModel,
    onRecipeClick: (Int) -> Unit,
    onAddClick: () -> Unit
) {
    val recipes by viewModel.recipes.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Мої рецепти", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE91E8C),
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = Color(0xFFE91E8C)
            ) {
                Text("+", color = Color.White, fontSize = 24.sp)
            }
        }
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(recipes, key = { it.id }) { recipe ->
                RecipeListItem(recipe = recipe, onClick = { onRecipeClick(recipe.id) })
            }
        }
    }
}

@Composable
fun RecipeListItem(recipe: Recipe, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(recipe.emoji, fontSize = 36.sp)
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(recipe.name, fontWeight = FontWeight.Bold)
                Text(recipe.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("⏱", fontSize = 12.sp, color = Color(0xFFE91E8C))
                    Text(" ${recipe.cookingTime} хв",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFE91E8C))
                }
            }
        }
    }
}