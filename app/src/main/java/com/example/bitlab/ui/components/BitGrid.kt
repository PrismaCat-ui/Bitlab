package com.example.bitlab.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.bitlab.domain.BitMath
import com.example.bitlab.ui.theme.Accent
import com.example.bitlab.ui.theme.BitOff
import com.example.bitlab.ui.theme.BitOnText
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Mono
import com.example.bitlab.ui.theme.Stroke
import com.example.bitlab.ui.theme.SurfaceHigh
import com.example.bitlab.ui.theme.TextMuted

@Composable
fun BitGrid(
    value: Int,
    onBitClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    compact: Boolean = false,
    accent: Color = Accent
) {
    BoxWithConstraints(modifier) {
        val gap = if (compact) Dimens.Cell.GapCompact else Dimens.Cell.Gap
        val byteGap = if (compact) Dimens.Cell.ByteGapCompact else Dimens.Cell.ByteGap
        val cell: Dp = ((maxWidth - gap * 7 - byteGap * 3) / 8)
            .coerceAtMost(if (compact) Dimens.Cell.MaxCompact else Dimens.Cell.Max)
            .coerceAtLeast(Dimens.Cell.Min)

        Column {
            for (row in 0..3) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    for (col in 0..7) {
                        if (col > 0) {
                            Spacer(Modifier.width(if (col == 4) byteGap else gap))
                        }
                        val index = 31 - row * 8 - col
                        BitCell(
                            bit = BitMath.bit(value, index),
                            cell = cell,
                            compact = compact,
                            enabled = enabled,
                            accent = accent,
                            onClick = { onBitClick(index) }
                        )
                    }
                }
                if (row < 3) {
                    Spacer(
                        Modifier.height(
                            if (compact) Dimens.Cell.RowSpacingCompact else Dimens.Cell.RowSpacing
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun BitCell(
    bit: Int,
    cell: Dp,
    compact: Boolean,
    enabled: Boolean,
    accent: Color,
    onClick: () -> Unit
) {
    val on = bit == 1
    val shape = RoundedCornerShape(if (compact) Dimens.Radius.Sm else Dimens.Radius.Md)
    val background = when {
        on -> accent
        compact -> SurfaceHigh
        else -> BitOff
    }
    val foreground = if (on) BitOnText else TextMuted

    Box(
        modifier = Modifier
            .size(cell)
            .clip(shape)
            .background(background)
            .border(1.dp, if (on) accent else Stroke, shape)
            .then(if (enabled) Modifier.clickable(onClick = onClick) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (on) "1" else "0",
            color = foreground,
            fontFamily = Mono,
            fontSize = if (compact) Dimens.FontSize.Medium else Dimens.FontSize.Xlarge,
            fontWeight = FontWeight.Bold
        )
    }
}