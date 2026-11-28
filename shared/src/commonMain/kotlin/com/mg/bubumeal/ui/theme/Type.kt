package com.mg.bubumeal.ui.theme

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import bubumeal.shared.generated.resources.Res
import bubumeal.shared.generated.resources.suit_bold
import bubumeal.shared.generated.resources.suit_medium
import bubumeal.shared.generated.resources.suit_regular
import bubumeal.shared.generated.resources.suit_semibold
import org.jetbrains.compose.resources.Font

/**
 * 모든 글자 스타일의 글꼴만 [family]로 바꾼다. 크기와 굵기는 그대로 둔다.
 * Expressive 컴포넌트가 쓰는 `*Emphasized` 스타일도 함께 바꿔, 나중에 그런 컴포넌트를 써도 시스템 글꼴이 섞이지 않게 한다.
 */
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
fun Typography.withFontFamily(family: FontFamily): Typography = copy(
    displayLargeEmphasized = displayLargeEmphasized.copy(fontFamily = family),
    displayMediumEmphasized = displayMediumEmphasized.copy(fontFamily = family),
    displaySmallEmphasized = displaySmallEmphasized.copy(fontFamily = family),
    headlineLargeEmphasized = headlineLargeEmphasized.copy(fontFamily = family),
    headlineMediumEmphasized = headlineMediumEmphasized.copy(fontFamily = family),
    headlineSmallEmphasized = headlineSmallEmphasized.copy(fontFamily = family),
    titleLargeEmphasized = titleLargeEmphasized.copy(fontFamily = family),
    titleMediumEmphasized = titleMediumEmphasized.copy(fontFamily = family),
    titleSmallEmphasized = titleSmallEmphasized.copy(fontFamily = family),
    bodyLargeEmphasized = bodyLargeEmphasized.copy(fontFamily = family),
    bodyMediumEmphasized = bodyMediumEmphasized.copy(fontFamily = family),
    bodySmallEmphasized = bodySmallEmphasized.copy(fontFamily = family),
    labelLargeEmphasized = labelLargeEmphasized.copy(fontFamily = family),
    labelMediumEmphasized = labelMediumEmphasized.copy(fontFamily = family),
    labelSmallEmphasized = labelSmallEmphasized.copy(fontFamily = family),
    displayLarge = displayLarge.copy(fontFamily = family),
    displayMedium = displayMedium.copy(fontFamily = family),
    displaySmall = displaySmall.copy(fontFamily = family),
    headlineLarge = headlineLarge.copy(fontFamily = family),
    headlineMedium = headlineMedium.copy(fontFamily = family),
    headlineSmall = headlineSmall.copy(fontFamily = family),
    titleLarge = titleLarge.copy(fontFamily = family),
    titleMedium = titleMedium.copy(fontFamily = family),
    titleSmall = titleSmall.copy(fontFamily = family),
    bodyLarge = bodyLarge.copy(fontFamily = family),
    bodyMedium = bodyMedium.copy(fontFamily = family),
    bodySmall = bodySmall.copy(fontFamily = family),
    labelLarge = labelLarge.copy(fontFamily = family),
    labelMedium = labelMedium.copy(fontFamily = family),
    labelSmall = labelSmall.copy(fontFamily = family),
)

/**
 * SUIT 글꼴(v2.0.5, OFL). Compose 리소스의 [Font]는 플랫폼마다 파일을 읽는 방법이 달라
 * Composable 안에서만 만들 수 있다.
 */
@Composable
fun suitFontFamily(): FontFamily = FontFamily(
    Font(Res.font.suit_regular, FontWeight.Normal),
    Font(Res.font.suit_medium, FontWeight.Medium),
    Font(Res.font.suit_semibold, FontWeight.SemiBold),
    Font(Res.font.suit_bold, FontWeight.Bold),
)
