sealed class Routes(val route: String) {

    data object Welcome : Routes("welcome")

    data object Onboarding : Routes("onboarding")

    data object Home : Routes("home")

    data object AudioLibrary : Routes("audio_library")

    data object Reflection : Routes("reflection")

    data object MyReflections : Routes("my_reflections")

    data object AudioPlayer : Routes("audio_player/{audioId}") {

        fun createRoute(audioId: Int): String {
            return "audio_player/$audioId"
        }
    }

    data object ReflectionDetail : Routes("reflection_detail")

    data object MyFuture : Routes("my_future")

    data object NewFutureLetter : Routes("new_future_letter")

    data object FutureLetterDetail : Routes(
        "future_letter_detail/{letterId}"
    ) {

        fun createRoute(letterId: Int): String {
            return "future_letter_detail/$letterId"
        }
    }
}
