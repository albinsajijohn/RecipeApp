package com.example.recipeapp.ui.screens




import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.recipeapp.R
import com.example.recipeapp.navigation.Routes
import kotlinx.coroutines.delay


@Composable
fun RecipeSplash(navController: NavController){
    val scale= remember { Animatable(0.6f) }
    val alpha = remember { Animatable(0f) }



    LaunchedEffect(Unit) {

        scale.animateTo(

            targetValue = 1f,

            animationSpec = tween(

                durationMillis = 1000,

                easing = FastOutSlowInEasing

            )

        )

        alpha.animateTo(

            targetValue = 1f,

            animationSpec = tween(1000)

        )

        delay(2000)

        navController.navigate(Routes.RECIPE_LIST){

            popUpTo(Routes.SPLASH){

                inclusive = true

            }

        }

    }

    Box(modifier = Modifier.fillMaxSize().background(brush = Brush.verticalGradient(colors = listOf(
        Color(0xFFB68B9A),
        Color(0xFFE91E63),
        Color(0xFFE81057),
        Color(0xFFEA3F86)
    ))),
        contentAlignment = Alignment.Center
    ){
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(painter = painterResource(id= R.drawable.recipe), contentDescription = "AppLogo",
                modifier= Modifier.size(120.dp).graphicsLayer{
                    scaleX=scale.value
                    scaleY=scale.value
                    this.alpha=alpha.value
                })
            Spacer(modifier = Modifier.size(20.dp))
            Text(
                text = "Recipe Data App",
                style = MaterialTheme.typography.headlineLarge.copy(color = Color.White, fontWeight = FontWeight.Bold),
                modifier= Modifier.graphicsLayer{this.alpha=alpha.value}
            )
        }
    }





}

