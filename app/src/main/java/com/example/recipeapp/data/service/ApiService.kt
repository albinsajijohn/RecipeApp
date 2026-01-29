package com.example.recipeapp.data.service

import com.example.recipeapp.data.model.CookBook
import retrofit2.http.GET

interface ApiService {
    @GET("recipes")
    suspend fun getRecipe(): CookBook
}

