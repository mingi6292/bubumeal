package com.mg.bubumeal.ui.weekly

import androidx.compose.ui.unit.Dp
import com.mg.bubumeal.domain.PlanSummary
import com.mg.bubumeal.domain.Week
import kotlinx.datetime.LocalDate

// 주간 식단표 자동 스크롤 판단. 이번 주를 "새로 열었을 때"만 오늘 카드로 가고,
// 사용자가 보던 자리는 빼앗지 않는다(설계 문서 4장).

/** 처음 보여 줄 카드 위치. 이 주에 오늘이 있으면 그 카드, 없으면 맨 위(월요일). */
fun todayCardIndex(week: Week, today: LocalDate): Int =
    week.days.indexOf(today).coerceAtLeast(0)

/**
 * 목록에서 처음 보여 줄 항목 번호. 목록 0번은 주 이동 영역 자리(세로 화면에서는 높이 0인 빈 항목)라
 * 하루 카드는 1번부터다. 이 주에 오늘이 있으면 그 카드, 없으면 0번(맨 위)이다.
 */
fun todayListIndex(week: Week, today: LocalDate): Int =
    if (today in week) HEADER_ITEM_COUNT + todayCardIndex(week, today) else 0

/** 하루 카드 앞에 있는 항목 수(주 이동 영역 자리 1개). */
const val HEADER_ITEM_COUNT = 1

/**
 * 스크롤 기준이 [newKey]가 됐을 때 오늘 카드로 스크롤할지. 마지막으로 스크롤한 기준 [scrolledKey]와 같으면 하지 않는다.
 * 목록은 처음부터 [startWeek]의 오늘 카드 위치로 만들어지므로, 아직 한 번도 스크롤하지 않았고 지금 주가 그 주면
 * 다시 스크롤하지 않는다. 식단표가 늦게 도착하는 사이 사용자가 움직인 자리를 빼앗지 않기 위해서다.
 */
fun shouldScrollToToday(newKey: String?, scrolledKey: String?, week: Week, startWeek: Week): Boolean = when {
    newKey == null || newKey == scrolledKey -> false
    scrolledKey == null && week == startWeek -> false
    else -> true
}

/** 가로 화면(폭이 높이보다 넓음)에서는 주 이동 영역을 목록 첫 항목으로 넣어 카드와 함께 스크롤한다. */
fun headerScrollsWithList(width: Dp, height: Dp): Boolean = width > height

/**
 * 스크롤 기준. 이 값이 바뀔 때만 스크롤한다. 식단표는 id로만 본다(동반자 연결만 바뀐 같은 식단표는 그대로).
 * 화면 회전 뒤에도 남도록 `rememberSaveable`에 넣기 쉬운 String이다. 식단표가 아직 없으면 null.
 */
fun weeklyScrollKey(plan: PlanSummary?, week: Week): String? =
    plan?.let { "${it.id.value}|${week.start}" }
