package com.juanp.santuario

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.juanp.santuario.data.SantuarioContainer
import com.juanp.santuario.navigation.SantuarioNavGraph
import com.juanp.santuario.ui.theme.SantuarioTheme

class MainActivity : ComponentActivity() {

    private lateinit var container: SantuarioContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        container = SantuarioContainer(applicationContext)

        enableEdgeToEdge()

        setContent {

            SantuarioTheme {

                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {

                    SantuarioNavGraph(
                        reflectionRepository = container.reflectionRepository,
                        futureLetterRepository = container.futureLetterRepository
                    )
                }
            }
        }
    }
}