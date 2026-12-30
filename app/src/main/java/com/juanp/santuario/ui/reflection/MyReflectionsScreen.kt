package com.juanp.santuario.ui.reflection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.juanp.santuario.data.repository.ReflectionRepository
import com.juanp.santuario.ui.theme.OliveGreen
import com.juanp.santuario.ui.theme.WarmBeige
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.clickable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun MyReflectionsScreen(
    reflectionRepository: ReflectionRepository,
    onReflectionClick: (String, Long) -> Unit
) {

    var reflections by remember {
        mutableStateOf<List<com.juanp.santuario.domain.Reflection>>(emptyList())
    }

    LaunchedEffect(Unit) {
        reflections = reflectionRepository.getAll()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OliveGreen)
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Mis reflexiones",
            color = WarmBeige,
            fontSize = 28.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {

            items(reflections) { reflection ->

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(WarmBeige)
                        .clickable {
                            onReflectionClick(
                                reflection.text,
                                reflection.createdAt
                            )
                        }
                        .padding(18.dp)
                ) {

                    Text(
                        text = SimpleDateFormat(
                            "dd/MM/yyyy",
                            Locale.getDefault()
                        ).format(Date(reflection.createdAt)),
                        color = OliveGreen,
                        fontSize = 13.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = reflection.text,
                        color = OliveGreen,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}