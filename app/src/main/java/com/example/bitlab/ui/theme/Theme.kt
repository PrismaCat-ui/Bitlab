package com.example.bitlab.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

/**
 * Слой «кода»: собирает MaterialTheme из визуальных токенов.
 * Никаких литералов здесь быть не должно — только ссылки на Palette/Color/Type/Shapes.
 */
@Composable
fun BitLabTheme(content: @Composable () -> Unit) {
    val scheme = darkColorScheme(
        primary            = Accent,
        onPrimary          = BitOnText,
        secondary          = Amber,
        onSecondary        = BitOnText,
        tertiary           = Violet,
        onTertiary         = BitOnText,
        background         = Bg,
        onBackground       = TextPrimary,
        surface            = Surface,
        onSurface          = TextPrimary,
        surfaceVariant     = SurfaceHigh,
        onSurfaceVariant   = TextMuted,
        outline            = Stroke,
        error              = Danger
    )

    MaterialTheme(
        colorScheme = scheme,
        typography  = AppTypography,
        shapes      = AppShapes,
        content     = content
    )
}