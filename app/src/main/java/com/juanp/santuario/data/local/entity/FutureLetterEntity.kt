package com.juanp.santuario.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "future_letters")
data class FutureLetterEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val text: String,

    val createdAt: Long,

    val unlockAt: Long
)

