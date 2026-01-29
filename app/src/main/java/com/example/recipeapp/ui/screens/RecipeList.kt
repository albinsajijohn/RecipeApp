package com.example.recipeapp.ui.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController

import com.example.recipeapp.ui.screens.components.RecipeCard
import com.example.recipeapp.viewmodel.RecipeVm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeList(
    navController: NavHostController,
    viewModel: RecipeVm
) {
    val recipes by viewModel.recipes.collectAsState()
    val loading by viewModel.loading.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Recipes",
                        color = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF8D7E8) // 🌸 light pink
                )
            )
        }
    ) { padding ->

        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.padding(padding)
            )
        } else {
            LazyColumn(
                modifier = Modifier.padding(padding)
            ) {
                items(recipes) { recipe ->
                    RecipeCard(recipe) {
                        viewModel.selectRecipe(recipe)
                        navController.navigate("details")
                    }
                }
            }
        }
    }
}