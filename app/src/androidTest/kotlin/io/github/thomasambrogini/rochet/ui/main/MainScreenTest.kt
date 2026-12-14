package io.github.thomasambrogini.rochet.ui.main

import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import org.junit.Before
import org.junit.Rule
import org.junit.Test

/** UI tests for [io.github.thomasambrogini.rochet.ui.main.MainScreen]. */
class MainScreenTest {

  @get:Rule val composeTestRule = createAndroidComposeRule<ComponentActivity>()

  @Before
  fun setup() {
    composeTestRule.setContent { MainScreen(count = 7, onIncrement = {}, onDecrement = {}) }
  }

  @Test
  fun count_isDisplayed() {
    composeTestRule.onNodeWithText("7").assertExists()
  }
}
