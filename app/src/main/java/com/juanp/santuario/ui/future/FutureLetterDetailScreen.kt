package com.juanp.santuario.ui.future

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.domain.FutureLetter
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun FutureLetterDetailScreen(
    letter: FutureLetter,
    onBackClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "✉️",
            fontSize = 64.sp
        )

        Spacer(
            modifier = Modifier.height(24.dp)
        )

        Text(
            text = "Una carta de tu pasado",
            color = WarmBeige,
            fontSize = 26.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(12.dp)
        )

        Text(
            text = "Escrita el ${formatDate(letter.createdAt)}",
            color = WarmBeige,
            fontSize = 14.sp
        )

        Spacer(
            modifier = Modifier.height(28.dp)
        )

        Text(
            text = letter.text,
            color = WarmBeige,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        Spacer(
            modifier = Modifier.height(32.dp)
        )

        Button(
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