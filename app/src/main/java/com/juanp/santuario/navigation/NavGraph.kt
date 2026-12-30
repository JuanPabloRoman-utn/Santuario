package com.juanp.santuario.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.juanp.santuario.data.audio.AudioRepository
import com.juanp.santuario.data.repository.ReflectionRepository
import com.juanp.santuario.domain.Reflection
import com.juanp.santuario.ui.audio.AudioLibraryScreen
import com.juanp.santuario.ui.audio.AudioPlayerScreen
import com.juanp.santuario.ui.home.HomeScreen
import com.juanp.santuario.ui.onboarding.OnboardingScreen
import com.juanp.santuario.ui.reflection.MyReflectionsScreen
import com.juanp.santuario.ui.reflection.ReflectionDetailScreen
import com.juanp.santuario.ui.reflection.ReflectionScreen
import com.juanp.santuario.ui.welcome.WelcomeScreen
import kotlinx.coroutines.launch
import com.juanp.santuario.data.repository.FutureLetterRepository
import com.juanp.santuario.ui.future.FutureScreen
import com.juanp.santuario.ui.future.NewFutureLetterScreen
import com.juanp.santuario.ui.future.FutureLetterDetailScreen
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.juanp.santuario.domain.FutureLetter
@Composable
fun SantuarioNavGraph(
    reflectionRepository: ReflectionRepository,
    futureLetterRepository: FutureLetterRepository
) {

    val navController = rememberNavController()

    val audioRepository = remember {
        AudioRepository()
    }

    val coroutineScope = rememberCoroutineScope()

    NavHost(
        navController = navController,
        startDestination = Routes.Welcome.route
    ) {

        composable(Routes.Welcome.route) {

            WelcomeScreen(
                onStartClick = {
                    navController.navigate(
                        Routes.Onboarding.route
                    )
                }
            )
        }

        composable(Routes.Onboarding.route) {

            OnboardingScreen(
                onFinishClick = {
                    navController.navigate(
                        Routes.Home.route
                    )
                }
            )
        }

        composable(Routes.Home.route) {

            HomeScreen(
                onReflectionClick = {
                    navController.navigate(
                        Routes.Reflection.route
                    )
                },
                onMyReflectionsClick = {
                    navController.navigate(
                        Routes.MyReflections.route
                    )
                },
                onAudioClick = {
                    navController.navigate(
                        Routes.AudioLibrary.route
                    )
                },
                onMyFutureClick = {
                    navController.navigate(
                        Routes.MyFuture.route
                    )
                }
            )
        }

        // ─────────────────────────────
        // BIBLIOTECA DE AUDIOS
        // ─────────────────────────────

        composable(Routes.AudioLibrary.route) {

            AudioLibraryScreen(
                audioRepository = audioRepository,
                onAudioClick = { audioId ->

                    navController.navigate(
                        Routes.AudioPlayer.createRoute(audioId)
                    )
                }
            )
        }

        // ─────────────────────────────
        // REPRODUCTOR
        // ─────────────────────────────

        composable(
            route = Routes.AudioPlayer.route,
            arguments = listOf(
                navArgument("audioId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val audioId =
                backStackEntry.arguments
                    ?.getInt("audioId")
                    ?: return@composable

            val audios =
                audioRepository.getAll()

            val currentIndex =
                audios.indexOfFirst {
                    it.id == audioId
                }

            val audio =
                audios.getOrNull(currentIndex)
                    ?: return@composable

            AudioPlayerScreen(
                audio = audio,

                onPreviousClick = {

                    if (currentIndex > 0) {

                        val previousAudio =
                            audios[currentIndex - 1]

                        navController.navigate(
                            Routes.AudioPlayer.createRoute(
                                previousAudio.id
                            )
                        )
                    }
                },

                onNextClick = {

                    if (currentIndex < audios.lastIndex) {

                        val nextAudio =
                            audios[currentIndex + 1]

                        navController.navigate(
                            Routes.AudioPlayer.createRoute(
                                nextAudio.id
                            )
                        )
                    }
                }
            )
        }

        // ─────────────────────────────
        // REFLEXIONES
        // ─────────────────────────────

        composable(Routes.Reflection.route) {

            ReflectionScreen(
                reflectionRepository = reflectionRepository
            )
        }

        composable(Routes.MyReflections.route) {

            MyReflectionsScreen(
                reflectionRepository = reflectionRepository,

                onReflectionClick = { reflectionText, createdAt ->

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set(
                            "reflectionText",
                            reflectionText
                        )

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set(
                            "createdAt",
                            createdAt
                        )

                    navController.navigate(
                        Routes.ReflectionDetail.route
                    )
                }
            )
        }

        composable(Routes.ReflectionDetail.route) {

            val reflectionText =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<String>("reflectionText")
                    ?: ""

            val createdAt =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<Long>("createdAt")
                    ?: 0L

            ReflectionDetailScreen(
                reflectionText = reflectionText,
                createdAt = createdAt,

                onDeleteClick = {

                    coroutineScope.launch {

                        reflectionRepository.delete(
                            Reflection(
                                text = reflectionText,
                                createdAt = createdAt
                            )
                        )

                        navController.popBackStack()
                    }
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Routes.MyFuture.route) {

            FutureScreen(
                futureLetterRepository = futureLetterRepository,

                onNewLetterClick = {
                    navController.navigate(
                        Routes.NewFutureLetter.route
                    )
                },

                onLetterClick = { letterId ->

                    navController.navigate(
                        Routes.FutureLetterDetail.createRoute(
                            letterId
                        )
                    )
                },

                onDeleteClick = { letter ->

                    futureLetterRepository.delete(letter)
                }
            )
        }

        composable(Routes.NewFutureLetter.route) {

            NewFutureLetterScreen(
                futureLetterRepository = futureLetterRepository,

                onSaved = {
                    navController.popBackStack()
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Routes.FutureLetterDetail.route,
            arguments = listOf(
                navArgument("letterId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val letterId =
                backStackEntry.arguments
                    ?.getInt("letterId")
                    ?: return@composable

            var letter by remember {
                mutableStateOf<FutureLetter?>(null)
            }

            LaunchedEffect(letterId) {

                letter = futureLetterRepository
                    .getAll()
                    .firstOrNull {
                        it.id == letterId
                    }
            }

            val currentLetter = letter

            if (currentLetter != null) {

                FutureLetterDetailScreen(
                    letter = currentLetter,

                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}