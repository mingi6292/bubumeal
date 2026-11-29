package com.mg.bubumeal.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mg.bubumeal.AppContainer
import com.mg.bubumeal.ui.theme.BubuMealTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertTrue

/**
 * 실제 화면(AppNavHost)을 그려 누르는 UI 테스트. Robolectric 위에서 JVM으로 돈다.
 */
@RunWith(AndroidJUnit4::class)
class AppNavHostUiTest {
    @get:Rule
    val composeRule = createComposeRule()

    private lateinit var navController: NavHostController

    private fun setUp() {
        composeRule.setContent {
            navController = rememberNavController()
            BubuMealTheme {
                AppNavHost(AppContainer(), navController)
            }
        }
    }

    /** 가짜 로그인(1초 대기)을 건너뛰고 주간 식단표에서 시작한다. 로그인 화면은 백스택에서 지운다. */
    private fun setUpAtWeekly() {
        setUp()
        composeRule.runOnIdle {
            navController.navigate(WeeklyRoute) { popUpTo<LoginRoute> { inclusive = true } }
        }
        composeRule.waitForIdle()
    }

    private val backStack: List<NavBackStackEntry>
        get() = navController.currentBackStack.value.filter { it.destination.route != null && it.destination.parent != null }

    private inline fun <reified T : Any> List<NavBackStackEntry>.countOf() = count { it.destination.hasRoute<T>() }

    private inline fun <reified T : Any> assertTopIs() {
        val top = composeRule.runOnIdle { navController.currentBackStackEntry }
        assertTrue(top?.destination?.hasRoute<T>() == true, "맨 위 화면: ${top?.destination?.route}")
    }

    @Test
    fun startsAtLogin() {
        setUp()
        composeRule.onNodeWithText("구글로 로그인").assertIsDisplayed()
    }

    @Test
    fun weeklyShowsSettings() {
        setUpAtWeekly()
        composeRule.onNodeWithText("설정").assertIsDisplayed()
        assertTopIs<WeeklyRoute>()
    }
}
