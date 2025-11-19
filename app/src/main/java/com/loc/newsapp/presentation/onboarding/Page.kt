package com.loc.newsapp.presentation.onboarding

import androidx.annotation.DrawableRes
import com.loc.newsapp.R

//3 onboarding pages(SKIP, NEXT)
data class Page(
    val title: String,
    val description: String,
    @DrawableRes val image: Int
)

val pages = listOf(
    Page(
        title = "Welcome to taaza khabar",
        description = "Ge all breaking news at once upfront.",
        image = R.drawable.onboarding1
    ),
    Page(
        title = "Welcome to taaza khabar",
        description = "Ge all breaking news at once upfront.",
        image = R.drawable.onboarding2
    ),
    Page(
        title = "Welcome to taaza khabar",
        description = "Ge all breaking news at once upfront.",
        image = R.drawable.onboarding3
    )
)