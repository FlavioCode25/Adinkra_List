package com.example.adinkra_list.data

import com.example.R
import com.example.adinkra_list.R
import com.example.adinkra_list.model.AdinkraSymbol

object AdinkraRepository {
    val symbols: List<AdinkraSymbol> = listOf(
        AdinkraSymbol(
            number = 1,
            name = "Sankofa",
            proverb = "Nunca é tarde para voltar e apanhar o que ficou atrás.",
            meaning = "Símbolo da sabedoria de aprender com o passado para construir o futuro.",
            symbolRes = R.drawable.adinkra_01
        ),
        AdinkraSymbol(
            number = 2,
            name = "Dwenini mmen",
            proverb = "O carneiro, ao atacar, não deve fazê-lo com os chifres e sim com o coração.",
            meaning = "Símbolo da humildade e da força da mente, do corpo e da alma. A luta não pode se basear na arrogância.",
            symbolRes = R.drawable.adinkra_02
        ),
        AdinkraSymbol(
            number = 3,
            name = "Akoko nan",
            proverb = "Os pés da galinha. A galinha pisa nos pintos, mas não os machuca.",
            meaning = "Símbolo da proteção materna e paterna e da disciplina temperada com paciência, compaixão e carinho.",
            symbolRes = R.drawable.adinkra_03
        )
    )
}