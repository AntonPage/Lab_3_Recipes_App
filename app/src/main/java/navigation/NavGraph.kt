package com.example.recipesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.recipesapp.ui.AddRecipeScreen
import com.example.recipesapp.ui.DetailsRecipeScreen
import com.example.recipesapp.ui.RecipesListScreen
import com.example.recipesapp.viewmodel.RecipeViewModel

@Composable
fun NavGraph(navController: NavHostController, viewModel: RecipeViewModel) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            RecipesListScreen(
                viewModel = viewModel,
                onRecipeClick = { id -> navController.navigate("details/$id") },
                onAddClick = { navController.navigate("add/-1") }
            )
        }
        composable(
            route = "details/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("recipeId") ?: return@composable
            DetailsRecipeScreen(
                recipeId = id,
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onEdit = { navController.navigate("add/$id") },
                onDelete = {
                    viewModel.deleteRecipe(id)
                    navController.popBackStack()
                }
            )
        }
        composable(
            route = "add/{recipeId}",
            arguments = listOf(navArgument("recipeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("recipeId") ?: -1
            AddRecipeScreen(
                recipeId = id,
                viewModel = viewModel,
                onSave = { navController.popBackStack() },
                onCancel = { navController.popBackStack() }
            )
        }
    }
}