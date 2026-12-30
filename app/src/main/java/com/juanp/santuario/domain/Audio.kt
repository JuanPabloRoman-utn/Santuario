package com.juanp.santuario.domain

enum class AudioCategory {
    FILOSOFIA,
    ESPIRITUALIDAD,
    REFLEXIONES
}

data class Audio(
    val id: Int,
    val title: String,
    val author: String,
    val category: AudioCategory,
    val audioResource: Int
)

