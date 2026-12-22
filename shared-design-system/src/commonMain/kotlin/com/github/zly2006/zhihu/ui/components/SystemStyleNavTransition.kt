/*
 * Zhihu++ - Free & Ad-Free Zhihu client for all platforms.
 * Copyright (C) 2024-2026, zly2006 <i@zly2006.me>
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation (version 3 only).
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package com.github.zly2006.zhihu.ui.components

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.ui.unit.LayoutDirection
import top.yukonga.miuix.kmp.nav.transition.NavMotion
import top.yukonga.miuix.kmp.nav.transition.NavSettleSpec
import top.yukonga.miuix.kmp.nav.transition.NavTransition
import top.yukonga.miuix.kmp.nav.transition.navGraphicsTransition

private val PageSlideEasing = CubicBezierEasing(0.22f, 0.12f, 0.18f, 1f)

// 手势、松手和普通返回共用同一坐标。底页固定，退场页到达屏幕外后才移除。
internal val SystemStyleNavTransition: NavTransition = navGraphicsTransition(
    motion = NavMotion(
        programmatic = NavSettleSpec.Tween(285, PageSlideEasing),
        commit = NavSettleSpec.Tween(230, PageSlideEasing),
        cancel = NavSettleSpec.Spring(stiffness = 900f, dampingRatio = 1f),
    ),
    scrim = { 0f },
) { scope ->
    val displacement = (-scope.relativeDepth).coerceIn(0f, 1f)
    val direction = if (scope.layoutDirection == LayoutDirection.Rtl) -1f else 1f
    translationX = direction * scope.layoutSize.width * displacement
    alpha = if (displacement >= 1f) 0f else 1f
}
