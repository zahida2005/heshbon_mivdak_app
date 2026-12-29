package com.heshbon.mivdak

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.heshbon.mivdak.ui.exam.ExamMarathonScreen
import com.heshbon.mivdak.ui.main.MainScreen
import com.heshbon.mivdak.ui.parents.ParentsScreen
import com.heshbon.mivdak.ui.shop.ShopScreen
import com.heshbon.mivdak.ui.station.StationPracticeScreen

@Composable
fun MainNavigation() {
    val backStack = rememberNavBackStack(Main)

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        entryProvider = entryProvider {
            entry<Main> {
                MainScreen(
                    onOpenStation = { topicId -> backStack.add(StationRoute(topicId)) },
                    onStartExamMarathon = { count -> backStack.add(ExamMarathonRoute(count)) },
                    onOpenParentsArea = { backStack.add(ParentsRoute) },
                    onOpenShop = { backStack.add(ShopRoute) }
                )
            }
            entry<StationRoute> { route ->
                StationPracticeScreen(
                    topicId = route.topicId,
                    onBackToMap = { backStack.removeLastOrNull() }
                )
            }
            entry<ExamMarathonRoute> { route ->
                ExamMarathonScreen(
                    questionCount = route.questionCount,
                    onBackToMap = { backStack.removeLastOrNull() },
                    onPracticeTopic = { topicId ->
                        backStack.removeLastOrNull()
                        backStack.add(StationRoute(topicId))
                    }
                )
            }
            entry<ParentsRoute> {
                ParentsScreen(
                    onBackToMap = { backStack.removeLastOrNull() },
                    onOpenStation = { topicId ->
                        backStack.removeLastOrNull()
                        backStack.add(StationRoute(topicId))
                    }
                )
            }
            entry<ShopRoute> {
                ShopScreen(
                    onBackToMap = { backStack.removeLastOrNull() }
                )
            }
        }
    )
}
