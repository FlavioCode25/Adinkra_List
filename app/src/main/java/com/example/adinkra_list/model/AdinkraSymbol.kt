package com.example.adinkra_list.model

import androidx.annotation.DrawableRes

data class AdinkraSymbol(
    val number: Int,
    val name: String,
    val proverb: String,
    val meaning: String,
    @param:DrawableRes val symbolRes: Int,
)