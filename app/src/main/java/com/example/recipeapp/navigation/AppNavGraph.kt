package com.example.recipeapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipeapp.ui.screens.RecipeDetails
import com.example.recipeapp.ui.screens.RecipeList
//import com.example.recipeapp.ui.screens.RecipeList
import com.example.recipeapp.ui.screens.RecipeSplash
import com.example.recipeapp.viewmodel.RecipeVm


@Composable
fun AppNavGraph(viewModel: RecipeVm) {
    val navController = rememberNavController()


    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            RecipeSplash(navController)

        }
        composable(Routes.RECIPE_LIST) {
            RecipeList(navController,viewModel)
        }
        composable(Routes.RECIPE_DETAILS) {
            RecipeDetails(navController,viewModel)
        }

    }
}