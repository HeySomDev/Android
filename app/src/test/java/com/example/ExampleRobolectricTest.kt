package com.example

import android.content.Context
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun `app name matches Celebrate`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Celebrate", appName)
    }

    @Test
    fun `clicking celebrate button shows congratulations and reset returns to ready state`() {
        composeTestRule.onNodeWithTag("ready_headline").assertIsDisplayed()
        composeTestRule.onNodeWithTag("celebrate_button").performClick()

        composeTestRule.onNodeWithTag("congrats_headline")
            .assertIsDisplayed()
            .assertTextEquals("Congratulations!")
        composeTestRule.onNodeWithTag("celebration_counter_badge")
            .assertIsDisplayed()

        composeTestRule.onNodeWithTag("reset_button").performClick()
        composeTestRule.onNodeWithTag("ready_headline").assertIsDisplayed()
    }
}
