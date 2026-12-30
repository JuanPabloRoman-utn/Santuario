package com.juanp.santuario.ui.future

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.data.repository.FutureLetterRepository
import com.juanp.santuario.domain.FutureLetter
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch

@Composable
fun NewFutureLetterScreen(
    futureLetterRepository: FutureLetterRepository,
    onSaved: () -> Unit,
    onBackClick: () -> Unit
) {

    var text by remember {
        mutableStateOf("")
    }

    var selectedMonths by remember {
        mutableStateOf(6)
    }

    val createdAt = System.currentTimeMillis()

    val unlockAt = remember(selectedMonths) {

        Calendar.getInstance().apply {
            timeInMillis = createdAt
            add(Calendar.MONTH, selectedMonths)
        }.timeInMillis
    }

    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Una carta para tu futuro",
            color = WarmBeige,
            fontSize = 26.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Escribile algo a la persona que vas a ser.",
            color = WarmBeige,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = "¿Cuándo querés volver a leerla?",
            color = WarmBeige,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            if (selectedMonths == 6) {

                Button(
                    onClick = {
                        selectedMonths = 6
                    }
                ) {
                    Text("6 meses")
                }

            } else {

                OutlinedButton(
                    onClick = {
                        selectedMonths = 6
                    }
                ) {
                    Text("6 meses")
                }
            }

            if (selectedMonths == 12) {

                Button(
                    onClick = {
                        selectedMonths = 12
                    }
                ) {
                    Text("1 año")
                }

            } else {

                OutlinedButton(
                    onClick = {
                        selectedMonths = 12
                    }
                ) {
                    Text("1 año")
                }
            }
        }

        Spacer(
            modifier = Modifier.height(20.dp)
        )

        Text(
            text = "La carta se abrirá el ${
                formatDate(unlockAt)
            }",
            color = WarmBeige,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        TextField(
            value = text,
            onValueChange = {
                text = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp),
            placeholder = {
                Text(
                    text = "Querido yo del futuro..."
                )
            }
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Button(
            onClick = {

                if (text.isNotBlank()) {

                    val letter = FutureLetter(
                        text = text.trim(),
                        createdAt = createdAt,
                        unlockAt = unlockAt
                    )

                    coroutineScope.launch {

                        futureLetterRepository.save(letter)

                        onSaved()
                    }
                }
            },
            enabled = text.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Guardar carta"
            )
        }

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        OutlinedButton(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Volver"
            )
        }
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

