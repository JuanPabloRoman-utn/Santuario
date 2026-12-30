package com.juanp.santuario.data.audio

import com.juanp.santuario.domain.Audio
import com.juanp.santuario.domain.AudioCategory

class AudioRepository {

    fun getAll(): List<Audio> {
        return audioCatalog
    }

    fun getByCategory(category: AudioCategory): List<Audio> {
        return audioCatalog.filter {
            it.category == category
        }
    }
}

