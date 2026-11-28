package com.mg.bubumeal.ui.weekly

import com.mg.bubumeal.domain.PlanId
import com.mg.bubumeal.domain.PlanRole
import com.mg.bubumeal.domain.PlanSummary
import com.mg.bubumeal.domain.Week
import androidx.compose.ui.unit.dp
import kotlinx.datetime.LocalDate
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class WeeklyScrollTest {

    private val week = Week.containing(LocalDate(2026, 11, 26))

    @Test
    fun todayIndex_thursday() =
        assertEquals(3, todayCardIndex(week, LocalDate(2026, 11, 26)))

    @Test
    fun todayIndex_otherWeekIsTop() =
        assertEquals(0, todayCardIndex(Week.containing(LocalDate(2026, 12, 3)), LocalDate(2026, 11, 26)))

    @Test
    fun todayIndex_yearBoundary() =
        assertEquals(4, todayCardIndex(Week.containing(LocalDate(2027, 1, 1)), LocalDate(2027, 1, 1)))

    @Test
    fun scrollKey_nullWithoutPlan() = assertNull(weeklyScrollKey(null, week))

    @Test
    fun scrollKey_changesWithPlanOrWeek() {
        val a = weeklyScrollKey(PlanSummary(PlanId("a"), PlanRole.OWNER), week)
        assertNotEquals(a, weeklyScrollKey(PlanSummary(PlanId("b"), PlanRole.COMPANION), week))
        assertNotEquals(a, weeklyScrollKey(PlanSummary(PlanId("a"), PlanRole.OWNER), week.next()))
    }

    @Test
    fun scrollKey_ignoresCompanionChange() = assertEquals(
        weeklyScrollKey(PlanSummary(PlanId("a"), PlanRole.OWNER, hasCompanion = false), week),
        weeklyScrollKey(PlanSummary(PlanId("a"), PlanRole.OWNER, hasCompanion = true), week),
    )

    // 목록 0번은 주 이동 영역 자리라, 하루 카드는 1번부터다.
    @Test
    fun listIndex_todayCardAfterHeader() =
        assertEquals(4, todayListIndex(week, LocalDate(2026, 11, 26)))

    @Test
    fun listIndex_otherWeekShowsHeader() =
        assertEquals(0, todayListIndex(week.next(), LocalDate(2026, 11, 26)))

    private val plan = PlanSummary(PlanId("a"), PlanRole.OWNER)

    // 목록은 처음부터 오늘 카드에서 시작한다. 식단표가 늦게 와서 기준이 처음 생길 때 다시 스크롤하면
    // 그 사이 사용자가 움직인 자리를 빼앗는다.
    @Test
    fun scroll_skipsFirstKeyOfStartWeek() =
        assertFalse(shouldScrollToToday(weeklyScrollKey(plan, week), scrolledKey = null, week = week, startWeek = week))

    @Test
    fun scroll_firstKeyOfOtherWeek() = assertTrue(
        shouldScrollToToday(weeklyScrollKey(plan, week.next()), scrolledKey = null, week = week.next(), startWeek = week),
    )

    @Test
    fun scroll_whenWeekChanges() = assertTrue(
        shouldScrollToToday(
            weeklyScrollKey(plan, week.next()),
            scrolledKey = weeklyScrollKey(plan, week),
            week = week.next(),
            startWeek = week,
        ),
    )

    @Test
    fun scroll_whenPlanChanges() = assertTrue(
        shouldScrollToToday(
            weeklyScrollKey(PlanSummary(PlanId("b"), PlanRole.COMPANION), week),
            scrolledKey = weeklyScrollKey(plan, week),
            week = week,
            startWeek = week,
        ),
    )

    @Test
    fun scroll_notForSameKey() {
        val key = weeklyScrollKey(plan, week)
        assertFalse(shouldScrollToToday(key, scrolledKey = key, week = week, startWeek = week))
    }

    @Test
    fun scroll_notWithoutPlan() =
        assertFalse(shouldScrollToToday(null, scrolledKey = null, week = week, startWeek = week))

    @Test
    fun header_inListWhenLandscape() = assertTrue(headerScrollsWithList(width = 800.dp, height = 360.dp))

    @Test
    fun header_fixedWhenPortrait() = assertFalse(headerScrollsWithList(width = 360.dp, height = 800.dp))
}
