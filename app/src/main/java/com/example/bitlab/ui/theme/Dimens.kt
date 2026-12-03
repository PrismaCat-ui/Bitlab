package com.example.bitlab.ui.theme

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Визуальный слой: все dp/sp токены.
 * Компоненты не содержат литералов .dp/.sp — только ссылки сюда.
 */
object Dimens {

    object Spacing {
        val P2  = 2.dp
        val P3  = 3.dp
        val P4  = 4.dp
        val P5  = 5.dp
        val P6  = 6.dp
        val P8  = 8.dp
        val P10 = 10.dp
        val P12 = 12.dp
        val P14 = 14.dp
        val P16 = 16.dp
        val P20 = 20.dp
    }

    object Radius {
        val Xs   = 3.dp
        val Sm   = 6.dp
        val Md   = 10.dp
        val Lg   = 16.dp
        val Xl   = 18.dp
        val Xxl  = 20.dp
        val Pill = 999.dp
    }

    object FontSize {
        val Tiny    = 9.sp
        val Xsmall  = 10.sp
        val Small   = 11.sp
        val Body    = 12.sp
        val Medium  = 13.sp
        val Xmedium = 15.sp
        val Large   = 16.sp
        val Xlarge  = 18.sp
        val Huge    = 24.sp
        val Display = 26.sp
        val Hero    = 42.sp
    }

    object Cell {
        val Gap            = 4.dp
        val GapCompact     = 2.dp
        val ByteGap        = 8.dp
        val ByteGapCompact = 4.dp
        val Max            = 52.dp
        val MaxCompact     = 42.dp
        val Min            = 24.dp
        val RowSpacing     = 5.dp
        val RowSpacingCompact = 3.dp
    }

    object Button {
        val Height = 76.dp
        val SymbolSize = 24.sp
        val CaptionSize = 11.sp
    }

    object Chip {
        val HPad   = 12.dp
        val VPad   = 6.dp
        val Dot    = 6.dp
    }

    object Panel {
        val Padding       = 14.dp
        val HeaderSpacing = 10.dp
    }

    object ValueCard {
        val Padding       = 16.dp
        val TitleSpacing  = 6.dp
        val SubSpacing    = 8.dp
        val BinSpacing    = 12.dp
        val ByteSpacing   = 4.dp
        val ByteRowSpacing= 10.dp
    }

    object Screen {
        val OuterPadding  = 16.dp
        val SectionSpacing= 14.dp
        val RowSpacing    = 10.dp
        val ChipSpacing   = 8.dp
        val BottomPadding = 20.dp
        val HeaderGap     = 12.dp
        val TabsGap       = 14.dp
    }
}