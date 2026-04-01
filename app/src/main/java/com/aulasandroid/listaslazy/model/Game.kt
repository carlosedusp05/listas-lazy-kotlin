package com.aulasandroid.listaslazy.model

import androidx.compose.foundation.interaction.PressInteraction

data class Game(
    val id: Long = 0,
    val title: String = "",
    val studio: String = "",
    val releaseYear: Int = 0
)