package com.mg.bubumeal.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.mg.bubumeal.AppContainer
import com.mg.bubumeal.ui.theme.BubuMealTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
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

    /** 백스택에 [T] 화면이 몇 개 쌓여 있는지. */
    private inline fun <reified T : Any> countInBackStack(): Int = composeRule.runOnIdle {
        navController.currentBackStack.value.count { it.destination.hasRoute<T>() }
    }

    /**
     * 프레임을 멈춘 채 [first]와 [second]를 연달아 누른다. 화면 전환이 그려지기 전이라 두 번째 탭도
     * 이전 화면의 버튼에 닿는다. 사람이 아주 빠르게 두 번 누른 상황이다.
     */
    private fun tapTwiceQuickly(first: String, second: String) {
        composeRule.mainClock.autoAdvance = false
        composeRule.onNodeWithText(first).performClick()
        composeRule.onNodeWithText(second).performClick()
        composeRule.mainClock.autoAdvance = true
        composeRule.waitForIdle()
    }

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

    // 이슈 #5: 버튼을 빠르게 두 번 눌러도 같은 화면이 두 번 쌓이지 않는다.
    @Test
    fun doubleTapSettingsAddsOneScreen() {
        setUpAtWeekly()
        tapTwiceQuickly("설정", "설정")
        assertEquals(1, countInBackStack<PlanSettingsRoute>())
        assertTopIs<PlanSettingsRoute>()
    }

    // 서로 다른 버튼을 빠르게 누르면 첫 번째 이동만 일어난다. launchSingleTop으로는 막을 수 없고
    // navigateFrom의 RESUMED 확인이 막는다.
    @Test
    fun settingsThenSwitchQuicklyOpensOnlySettings() {
        setUpAtWeekly()
        tapTwiceQuickly("설정", "내 식단표 ▼")
        assertEquals(0, countInBackStack<PlanSwitchRoute>())
        assertTopIs<PlanSettingsRoute>()
    }
}
