package com.juanp.santuario.domain

data class FutureLetter(
    val id: Int = 0,
    val text: String,
    val createdAt: Long,
    val unlockAt: Long
)

