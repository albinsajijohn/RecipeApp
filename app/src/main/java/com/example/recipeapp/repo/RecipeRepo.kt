package com.example.recipeapp.repo

import com.example.recipeapp.data.service.RecipeInstance

class RecipeRepo {
    suspend fun getRecipe()= RecipeInstance.api.getRecipe()
}
