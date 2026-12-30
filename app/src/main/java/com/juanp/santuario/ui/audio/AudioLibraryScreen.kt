package com.juanp.santuario.ui.audio

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.data.audio.AudioRepository
import com.juanp.santuario.domain.Audio
import com.juanp.santuario.domain.AudioCategory
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige

@Composable
fun AudioLibraryScreen(
    audioRepository: AudioRepository,
    onAudioClick: (Int) -> Unit
) {

    val audios = audioRepository.getAll()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(horizontal = 28.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Escuchar",
            color = WarmBeige,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Una pausa para escuchar y reflexionar.",
            color = WarmBeige,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            item {
                AudioCategorySection(
                    title = "🏛️ Filosofía",
                    audios = audios.filter {
                        it.category == AudioCategory.FILOSOFIA
                    },
                    onAudioClick = onAudioClick
                )
            }

            item {
                AudioCategorySection(
                    title = "✝️ Espiritualidad",
                    audios = audios.filter {
                        it.category == AudioCategory.ESPIRITUALIDAD
                    },
                    onAudioClick = onAudioClick
                )
            }

            item {
                AudioCategorySection(
                    title = "🌿 Reflexiones",
                    audios = audios.filter {
                        it.category == AudioCategory.REFLEXIONES
                    },
                    onAudioClick = onAudioClick
                )
            }
        }
    }
}

@Composable
private fun AudioCategorySection(
    title: String,
    audios: List<Audio>,
    onAudioClick: (Int) -> Unit
) {

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {

        Text(
            text = title,
            color = WarmBeige,
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (audios.isEmpty()) {

            Text(
                text = "Todavía no hay audios en esta categoría.",
                color = WarmBeige,
                fontSize = 14.sp
            )

        } else {

            audios.forEach { audio ->

                AudioCard(
                    audio = audio,
                    onClick = {
                        onAudioClick(audio.id)
                    }
                )

                Spacer(modifier = Modifier.height(10.dp))
            }
        }
    }
}

@Composable
private fun AudioCard(
    audio: Audio,
    onClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            }
            .background(WarmBeige)
            .padding(16.dp)
    ) {

        Text(
            text = audio.title,
            color = OliveGreen,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = audio.author,
            color = OliveGreen,
            fontSize = 14.sp
        )

    }
}