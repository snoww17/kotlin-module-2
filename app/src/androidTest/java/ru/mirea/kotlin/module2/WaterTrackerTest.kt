package ru.mirea.kotlin.module2

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WaterTrackerTest {
    @get:Rule
    val compose = createComposeRule()

    @Before
    fun openTracker() {
        compose.setContent { ModuleTheme { WaterTracker() } }
    }

    @Test
    fun addButtonIncreasesVolumeBy250EachTime() {
        val addButton = compose.onNodeWithText("+250 мл").assertIsDisplayed()
        compose.onNodeWithText("0 мл").assertIsDisplayed()

        addButton.performClick()
        compose.onNodeWithText("250 мл").assertIsDisplayed()
        addButton.performClick()
        compose.onNodeWithText("500 мл").assertIsDisplayed()
    }

    @Test
    fun finishDayButtonResetsVolume() {
        val finishButton = compose.onNodeWithText("Завершить день").assertIsDisplayed()
        addGlasses(1)

        finishButton.performClick()

        compose.onNodeWithText("0 мл").assertIsDisplayed()
    }

    @Test
    fun displaysStreakAfterTwoDaysAtOrAboveGoal() {
        assertStreak(0)
        addGlasses(6)
        finishDay()
        assertStreak(1)
        addGlasses(7)
        finishDay()
        assertStreak(2)
    }

    @Test
    fun aDayBelowGoalResetsTheStreak() {
        addGlasses(6)
        finishDay()
        assertStreak(1)
        addGlasses(5)
        finishDay()
        assertStreak(0)
    }

    private fun addGlasses(count: Int) {
        repeat(count) { compose.onNodeWithText("+250 мл").performClick() }
    }

    private fun finishDay() {
        compose.onNodeWithText("Завершить день").performClick()
    }

    private fun assertStreak(expected: Int) {
        compose.onNodeWithText("Дней подряд с 1500 мл и больше: $expected").assertIsDisplayed()
    }
}
