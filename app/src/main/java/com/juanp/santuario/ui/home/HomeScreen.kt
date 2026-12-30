package com.juanp.santuario.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.ui.components.SantuarioButton
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import androidx.compose.ui.tooling.preview.Preview
import com.juanp.santuario.ui.theme.SantuarioTheme
import androidx.compose.foundation.clickable

@Composable
fun HomeScreen(
    onReflectionClick: () -> Unit,
    onMyReflectionsClick: () -> Unit,
    onAudioClick: () -> Unit,
    onMyFutureClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(horizontal = 28.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.SpaceBetween,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // SALUDO
        Spacer(modifier = Modifier.height(10.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Buenas tardes",
                color = WarmBeige,
                fontSize = 24.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "¿Cómo estás hoy?",
                color = WarmBeige,
                fontSize = 19.sp,
                textAlign = TextAlign.Center
            )
        }


        // CENTRO

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "🌿🐼",
                fontSize = 72.sp
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "\"Este momento es solamente tuyo.\"",
                color = WarmBeige,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            SantuarioButton(
                text = "🌿  Reflexionar",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp),
                onClick = {
                    onReflectionClick()
                }
            )
        }


        // HERRAMIENTAS

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "¿Qué necesitás ahora?",
                color = WarmBeige,
                fontSize = 18.sp
            )

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Text(
                    text = "✍️\nEscribir",
                    color = WarmBeige,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable {
                        onMyReflectionsClick()
                    }
                )

                Text(
                    text = "🎧\nEscuchar",
                    color = WarmBeige,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable {
                        onAudioClick()
                    }
                )

                Text(
                    text = "✉️\nMi futuro",
                    color = WarmBeige,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.clickable {
                        onMyFutureClick()
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    SantuarioTheme {
        HomeScreen(
            onReflectionClick = {},
            onMyReflectionsClick = {},
            onAudioClick = {},
            onMyFutureClick = {}
        )
    }
}


