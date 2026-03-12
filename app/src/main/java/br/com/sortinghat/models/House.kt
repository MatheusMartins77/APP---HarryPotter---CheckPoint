package br.com.sortinghat.models

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color

data class House(
    val name : String,
    @DrawableRes val imageRes : Int,
    val color: Color
)