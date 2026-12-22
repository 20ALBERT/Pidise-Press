package com.example

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class PidisePressLaunchTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun appLaunchesAndNavigatesAllScreens() {
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("topbar_language_toggle").assertExists().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("topbar_language_toggle").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_authors").assertExists().performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_faq").assertExists().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("faq_item_languages").performClick()
        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithTag("nav_books").assertExists().performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("showcase_cover_work-wisely-invest-smartly")
            .performScrollTo()
            .performClick()
        composeTestRule.mainClock.advanceTimeBy(1000)
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("detail_back_button").assertExists().performClick()
        composeTestRule.mainClock.advanceTimeBy(1000)
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithTag("nav_books").assertExists()
    }
}
