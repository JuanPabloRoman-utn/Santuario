package com.juanp.santuario.ui.reflection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.ui.components.SantuarioButton
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import com.juanp.santuario.data.repository.ReflectionRepository
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.LaunchedEffect

@Composable
fun ReflectionScreen(reflectionRepository: ReflectionRepository) {

    var reflectionText by remember {
        mutableStateOf("")
    }

    val coroutineScope = rememberCoroutineScope()

    var savedReflections by remember {
        mutableStateOf<List<com.juanp.santuario.domain.Reflection>>(emptyList())
    }

    LaunchedEffect(Unit) {
        savedReflections = reflectionRepository.getAll()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(horizontal = 28.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Reflexionar",
            color = WarmBeige,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        Text(
            text = "\"¿Qué estuvo ocupando\ntu mente hoy?\"",
            color = WarmBeige,
            fontSize = 22.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Tomate unos minutos para escribirlo.",
            color = WarmBeige,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Reflexiones guardadas: ${savedReflections.size}",
            color = WarmBeige,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(28.dp))

        BasicTextField(
            value = reflectionText,
            onValueChange = {
                reflectionText = it
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(WarmBeige)
                .padding(16.dp),
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 16.sp
            ),
            decorationBox = { innerTextField ->

                if (reflectionText.isEmpty()) {
                    Text(
                        text = "Escribí acá lo que quieras...",
                        color = OliveGreen,
                        fontSize = 16.sp
                    )
                }

                innerTextField()
            }
        )

        Spacer(modifier = Modifier.height(28.dp))

        SantuarioButton(
            text = "Guardar reflexión",
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                if (reflectionText.isNotBlank()) {

                    coroutineScope.launch {

                        reflectionRepository.save(
                            com.juanp.santuario.domain.Reflection(
                                text = reflectionText,
                                createdAt = System.currentTimeMillis()
                            )
                        )

                        reflectionText = ""
                    }
                }
            }
        )
    }
}
