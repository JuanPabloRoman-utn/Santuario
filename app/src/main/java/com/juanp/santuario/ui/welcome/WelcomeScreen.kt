package com.juanp.santuario.ui.welcome

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.R
import com.juanp.santuario.ui.components.SantuarioButton
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige

@Composable
fun WelcomeScreen(
    onStartClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(horizontal = 32.dp),

        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.logosantuario),
            contentDescription = "Logo Santuario",
            modifier = Modifier.size(170.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "Santuario",
            color = WarmBeige,
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Un espacio para volver a vos",
            color = WarmBeige,
            textAlign = TextAlign.Center,
            fontSize = 18.sp
        )

        Spacer(modifier = Modifier.height(64.dp))

        SantuarioButton(
            text = "Comenzar",
            modifier = Modifier.fillMaxWidth(),
            onClick = onStartClick
        )
    }
}