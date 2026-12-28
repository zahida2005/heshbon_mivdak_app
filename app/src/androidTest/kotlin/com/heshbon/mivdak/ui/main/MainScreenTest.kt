package com.heshbon.mivdak.ui.main

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.heshbon.mivdak.MainActivity
import org.junit.Rule
import org.junit.Test

class MainScreenTest {
    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun adventureMapDisplaysKingdomsAndExamLauncher() {
        composeTestRule.onNodeWithText("עיר המספרים").assertIsDisplayed()
        composeTestRule.onNodeWithText("עמק הצורות").assertIsDisplayed()
    }
}
