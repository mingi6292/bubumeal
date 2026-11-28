package com.mg.bubumeal.ui.weekly

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

// 주 이동 화살표. 글자(‹ ›)는 시스템 글자 크기를 따라 커져 버튼 밖으로 잘리므로, 크기가 dp로 고정되는 벡터 아이콘으로 그린다.
// 아이콘 라이브러리를 새로 넣지 않으려고 Material의 chevron 모양(24×24 좌표)을 직접 옮겨 적었다.

private fun chevron(name: String, pathData: String): ImageVector =
    ImageVector.Builder(name = name, defaultWidth = 24.dp, defaultHeight = 24.dp, viewportWidth = 24f, viewportHeight = 24f)
        // 색은 Icon의 tint가 덮어쓰므로 아무 색이나 둔다.
        .addPath(pathData = addPathNodes(pathData), fill = SolidColor(Color.Black))
        .build()

internal val ChevronLeft: ImageVector by lazy { chevron("ChevronLeft", "M15.41,7.41L14,6l-6,6 6,6 1.41,-1.41L10.83,12z") }

internal val ChevronRight: ImageVector by lazy { chevron("ChevronRight", "M10,6L8.59,7.41 13.17,12l-4.58,4.59L10,18l6,-6z") }
