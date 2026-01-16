package com.example.interactionsdk

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PasswordStrengthMeterTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun strongPassword_showsStrongText() {

        composeTestRule.onNodeWithText("Next").performClick()

        composeTestRule.onNodeWithText("Password").performTextInput("Teezzi208!$")

        composeTestRule.onNodeWithTag("strengthText").assertIsDisplayed()
    }

}
