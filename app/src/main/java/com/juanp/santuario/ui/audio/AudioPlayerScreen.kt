package com.juanp.santuario.ui.audio

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material3.IconButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.juanp.santuario.domain.Audio
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import kotlinx.coroutines.delay

@Composable
fun AudioPlayerScreen(
    audio: Audio,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit
) {

    val context = LocalContext.current

    val exoPlayer = remember {

        ExoPlayer.Builder(context)
            .build()
    }

    var isPlaying by remember {
        mutableStateOf(false)
    }

    var currentPosition by remember {
        mutableLongStateOf(0L)
    }

    var duration by remember {
        mutableLongStateOf(0L)
    }

    /*
     * Cuando cambia el audio,
     * cambiamos el MediaItem del mismo ExoPlayer.
     */
    LaunchedEffect(audio.audioResource) {

        exoPlayer.setMediaItem(
            MediaItem.fromUri(
                "android.resource://${context.packageName}/${audio.audioResource}"
            )
        )

        exoPlayer.prepare()

        exoPlayer.play()

        isPlaying = true
    }

    DisposableEffect(exoPlayer) {

        onDispose {
            exoPlayer.release()
        }
    }

    LaunchedEffect(exoPlayer) {

        while (true) {

            currentPosition =
                exoPlayer.currentPosition.coerceAtLeast(0L)

            duration =
                exoPlayer.duration.coerceAtLeast(0L)

            isPlaying =
                exoPlayer.isPlaying

            delay(500)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "🎧",
            fontSize = 64.sp
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = audio.title,
            color = WarmBeige,
            fontSize = 26.sp
        )

        Spacer(
            modifier = Modifier.height(8.dp)
        )

        Text(
            text = audio.author,
            color = WarmBeige,
            fontSize = 17.sp
        )

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        Slider(
            value = if (duration > 0) {
                currentPosition.toFloat() / duration.toFloat()
            } else {
                0f
            },
            onValueChange = { value ->

                if (duration > 0) {

                    exoPlayer.seekTo(
                        (value * duration).toLong()
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Text(
                text = formatTime(currentPosition),
                color = WarmBeige,
                fontSize = 13.sp
            )

            Text(
                text = formatTime(duration),
                color = WarmBeige,
                fontSize = 13.sp
            )
        }

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(
                onClick = onPreviousClick
            ) {

                androidx.compose.material3.Icon(
                    imageVector = Icons.Default.SkipPrevious,
                    contentDescription = "Anterior",
                    tint = WarmBeige
                )
            }

            IconButton(
                onClick = {

                    if (exoPlayer.isPlaying) {

                        exoPlayer.pause()

                    } else {

                        exoPlayer.play()
                    }
                }
            ) {

                androidx.compose.material3.Icon(
                    imageVector = if (isPlaying) {
                        Icons.Default.Pause
                    } else {
                        Icons.Default.PlayArrow
                    },
                    contentDescription = "Reproducir o pausar",
                    tint = WarmBeige
                )
            }

            IconButton(
                onClick = onNextClick
            ) {

                androidx.compose.material3.Icon(
                    imageVector = Icons.Default.SkipNext,
                    contentDescription = "Siguiente",
                    tint = WarmBeige
                )
            }
        }
    }
}

private fun formatTime(milliseconds: Long): String {

    val totalSeconds = milliseconds / 1000

    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60

    return String.format(
        "%02d:%02d",
        minutes,
        seconds
    )
}