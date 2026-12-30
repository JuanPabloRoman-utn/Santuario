package com.juanp.santuario.ui.future

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.data.repository.FutureLetterRepository
import com.juanp.santuario.domain.FutureLetter
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.foundation.clickable
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch

@Composable
fun FutureScreen(
    futureLetterRepository: FutureLetterRepository,
    onNewLetterClick: () -> Unit,
    onLetterClick: (Int) -> Unit,
    onDeleteClick: suspend (FutureLetter) -> Unit
){

    var letters by remember {
        mutableStateOf<List<FutureLetter>>(emptyList())
    }

    var letterToDelete by remember {
        mutableStateOf<FutureLetter?>(null)
    }

    val coroutineScope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        letters = futureLetterRepository.getAll()
    }

    val currentTime = System.currentTimeMillis()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(
                horizontal = 28.dp,
                vertical = 32.dp
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Mi futuro",
            color = WarmBeige,
            fontSize = 28.sp
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Un mensaje para la persona que vas a ser.",
            color = WarmBeige,
            fontSize = 16.sp
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        Text(
            text = "✉️",
            fontSize = 64.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "Escribile algo a tu yo del futuro.",
            color = WarmBeige,
            fontSize = 18.sp
        )

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        androidx.compose.material3.Button(
            onClick = onNewLetterClick
        ) {

            Text(
                text = "Escribir una carta"
            )
        }

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            items(letters) { letter ->

                val isAvailable =
                    letter.unlockAt <= currentTime

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(
                            RoundedCornerShape(18.dp)
                        )
                        .background(WarmBeige)
                        .then(
                            if (isAvailable) {
                                Modifier.clickable {
                                    onLetterClick(letter.id)
                                }
                            } else {
                                Modifier
                            }
                        )
                        .padding(18.dp)
                ) {

                    Text(
                        text = if (isAvailable) {
                            "✉️ Carta disponible"
                        } else {
                            "🔒 Carta guardada"
                        },
                        color = OliveGreen,
                        fontSize = 18.sp
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = if (isAvailable) {
                            "Ya llegó el momento de volver a leerla."
                        } else {
                            "Podrás abrirla el ${
                                formatDate(letter.unlockAt)
                            }."
                        },
                        color = OliveGreen,
                        fontSize = 14.sp
                    )

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    TextButton(
                        onClick = {
                            letterToDelete = letter
                        }
                    ) {
                        Text(
                            text = "🗑️ Eliminar",
                            color = OliveGreen
                        )
                    }
                }
            }
        }
    }
    if (letterToDelete != null) {

        AlertDialog(
            onDismissRequest = {
                letterToDelete = null
            },

            title = {
                Text(
                    text = "¿Eliminar carta?"
                )
            },

            text = {
                Text(
                    text = "Esta carta se eliminará definitivamente."
                )
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        val letter = letterToDelete
                            ?: return@TextButton

                        coroutineScope.launch {

                            onDeleteClick(letter)

                            letters = futureLetterRepository.getAll()

                            letterToDelete = null
                        }
                    }
                ) {

                    Text(
                        text = "Eliminar"
                    )
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        letterToDelete = null
                    }
                ) {

                    Text(
                        text = "Cancelar"
                    )
                }
            }
        )
    }
}

private fun formatDate(
    timestamp: Long
): String {

    return SimpleDateFormat(
        "dd/MM/yyyy",
        Locale.getDefault()
    ).format(
        Date(timestamp)
    )
}

