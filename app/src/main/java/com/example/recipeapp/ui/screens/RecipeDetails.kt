package com.example.recipeapp.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import com.example.recipeapp.viewmodel.RecipeVm

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecipeDetails(
    navController: NavHostController,
    viewModel: RecipeVm
) {

    val recipe by viewModel.selectedRecipe.collectAsState()
    if (recipe == null) return

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Recipe Details",
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = androidx.compose.ui.graphics.Color(0xFFF8D7E8)
                )
            )
        }
    ){ paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {


            AsyncImage(
                model = recipe!!.image,
                contentDescription = "Recipe Image",
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = recipe!!.name,
                style = MaterialTheme.typography.displayMedium
            )

            Spacer(modifier = Modifier.height(8.dp))


            Text("⭐ Rating : ${recipe!!.rating}")
            Text("🔥 Difficulty : ${recipe!!.difficulty}")
            Text("⏱ Prep Time : ${recipe!!.prepTimeMinutes} mins")
            Text("🍳 Cook Time : ${recipe!!.cookTimeMinutes} mins")

            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "🧂 Ingredients",
                style = MaterialTheme.typography.displayMedium
            )
            recipe!!.ingredients.forEach { ingredient ->
                Text("• $ingredient")
            }

            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "📋 Instructions",
                style = MaterialTheme.typography.displayMedium
            )
            recipe!!.instructions.forEachIndexed { index, step ->
                Text("${index + 1}. $step")
            }

            Spacer(modifier = Modifier.height(16.dp))


            Text(
                text = "🍽 Meal Type",
                style = MaterialTheme.typography.titleMedium
            )
            Text(recipe!!.mealType.joinToString(", "))
        }
    }
}
