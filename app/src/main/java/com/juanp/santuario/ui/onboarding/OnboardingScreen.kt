package com.juanp.santuario.ui.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.ui.components.SantuarioButton
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import com.juanp.santuario.R
import androidx.compose.foundation.layout.size

@Composable
fun OnboardingScreen(
    onFinishClick: () -> Unit
) {

    var currentPage by remember {
        mutableIntStateOf(0)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(horizontal = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(
                id = when (currentPage) {
                    0 -> R.drawable.panda_te
                    1 -> R.drawable.panda_lupa
                    else -> R.drawable.panda_escribiendo
                }
            ),
            contentDescription = "Panda de Santuario",
            modifier = Modifier.size(280.dp)
        )

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = when (currentPage) {
                0 -> "A veces necesitamos parar."
                1 -> "Mirar hacia adentro también es avanzar."
                else -> "Lo que sentís merece un espacio."
            },
            color = WarmBeige,
            fontSize = 26.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = when (currentPage) {
                0 -> "Dejar afuera el ruido.\nRespirar.\nY simplemente estar."
                1 -> "Conocé lo que sentís,\nentendé lo que pensás\ny descubrí lo que necesitás."
                else -> "Escribí, soltá, reflexioná\ny empezá a volver a vos."
            },
            color = WarmBeige,
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = when (currentPage) {
                0 -> "● ○ ○"
                1 -> "○ ● ○"
                else -> "○ ○ ●"
            },
            color = WarmBeige,
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        SantuarioButton(
            text = if (currentPage == 2) {
                "Entrar a mi Santuario"
            } else {
                "Continuar"
            },
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                if (currentPage < 2) {
                    currentPage++
                } else {
                    onFinishClick()
                }
            }
        )
    }
}
