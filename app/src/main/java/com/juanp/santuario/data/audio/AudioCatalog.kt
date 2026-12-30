package com.juanp.santuario.data.audio

import com.juanp.santuario.R
import com.juanp.santuario.domain.Audio
import com.juanp.santuario.domain.AudioCategory

val audioCatalog = listOf(

    Audio(
        id = 1,
        title = "Meditaciones",
        author = "Marco Aurelio",
        category = AudioCategory.FILOSOFIA,
        audioResource = R.raw.marco_aurelio1
    ),

    Audio(
        id = 2,
        title = "Confesiones",
        author = "San Agustín de Hipona",
        category = AudioCategory.ESPIRITUALIDAD,
        audioResource = R.raw.san_agustin1
    ),

    Audio(
        id = 3,
        title = "Suma Teológica",
        author = "Santo Tomás de Aquino",
        category = AudioCategory.ESPIRITUALIDAD,
        audioResource = R.raw.santo_tomas1
    ),

    Audio(
        id = 4,
        title = "Reflexión I",
        author = "Santuario",
        category = AudioCategory.REFLEXIONES,
        audioResource = R.raw.santuario1
    )
)

