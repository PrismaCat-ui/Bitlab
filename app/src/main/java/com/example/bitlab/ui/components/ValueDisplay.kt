package com.example.bitlab.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitlab.domain.BitMath
import com.example.bitlab.ui.theme.Accent
import com.example.bitlab.ui.theme.Amber
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Mono
import com.example.bitlab.ui.theme.ResultColor
import com.example.bitlab.ui.theme.Stroke
import com.example.bitlab.ui.theme.Strings
import com.example.bitlab.ui.theme.Surface
import com.example.bitlab.ui.theme.TextMuted
import com.example.bitlab.ui.theme.TextPrimary

@Composable
fun ValueDisplay(value: Int, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimens.Radius.Xxl),
        colors = CardDefaults.cardColors(containerColor = Surface, contentColor = TextPrimary),
        border = BorderStroke(1.dp, Stroke)
    ) {
        Column(Modifier.padding(Dimens.ValueCard.Padding)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    Strings.ValueTitle,
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 2.sp),
                    color = TextMuted
                )
                Spacer(Modifier.weight(1f))
                Row(
                    modifier = Modifier
                        .border(1.dp, Stroke, RoundedCornerShape(Dimens.Radius.Xxl))
                        .padding(
                            horizontal = Dimens.Spacing.P8,
                            vertical = Dimens.Spacing.P3
                        ),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(
                        Modifier
                            .width(Dimens.Chip.Dot)
                            .height(Dimens.Chip.Dot)
                            .background(Accent, RoundedCornerShape(Dimens.Radius.Xs))
                    )
                    Spacer(Modifier.width(Dimens.Spacing.P5))
                    Text(
                        Strings.Live,
                        color = TextMuted,
                        fontSize = Dimens.FontSize.Tiny,
                        fontFamily = Mono
                    )
                }
            }

            Spacer(Modifier.height(Dimens.ValueCard.TitleSpacing))
            Text(
                value.toString(),
                fontFamily = Mono,
                fontSize = Dimens.FontSize.Hero,
                fontWeight = FontWeight.Bold,
                color = Amber
            )
            if (value < 0) {
                Text(
                    Strings.unsigned(BitMath.unsigned(value)),
                    color = TextMuted,
                    fontSize = Dimens.FontSize.Small
                )
            }

            Spacer(Modifier.height(Dimens.ValueCard.SubSpacing))
            Text(
                BitMath.hex(value),
                fontFamily = Mono,
                fontSize = Dimens.FontSize.Xlarge,
                fontWeight = FontWeight.Medium,
                color = Accent
            )

            Spacer(Modifier.height(Dimens.ValueCard.BinSpacing))
            Text(
                Strings.Bin,
                color = TextMuted,
                fontSize = Dimens.FontSize.Tiny,
                fontFamily = Mono
            )
            Spacer(Modifier.height(Dimens.ValueCard.ByteSpacing))
            Row(horizontalArrangement = Arrangement.spacedBy(Dimens.ValueCard.ByteRowSpacing)) {
                for (byteIndex in 3 downTo 0) {
                    Column {
                        Text(
                            Strings.byteLabel(byteIndex),
                            color = TextMuted,
                            fontSize = Dimens.FontSize.Tiny,
                            fontFamily = Mono
                        )
                        Text(
                            BitMath.byteBits(value, byteIndex),
                            color = if (byteIndex == 0) ResultColor else TextPrimary,
                            fontSize = Dimens.FontSize.Xmedium,
                            fontFamily = Mono,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CompactValue(value: Int, color: Color, modifier: Modifier = Modifier) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        Text(
            value.toString(),
            fontFamily = Mono,
            fontSize = Dimens.FontSize.Large,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Spacer(Modifier.width(Dimens.Spacing.P8))
        Text(
            BitMath.hex(value),
            fontFamily = Mono,
            fontSize = Dimens.FontSize.Small,
            color = TextMuted
        )
    }
}