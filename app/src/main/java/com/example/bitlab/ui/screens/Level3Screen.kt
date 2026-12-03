package com.example.bitlab.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.bitlab.domain.BitMath
import com.example.bitlab.presentation.Level3Controller
import com.example.bitlab.presentation.NumberInputController
import com.example.bitlab.ui.components.BitGrid
import com.example.bitlab.ui.components.CompactValue
import com.example.bitlab.ui.components.MiniChip
import com.example.bitlab.ui.components.NumberField
import com.example.bitlab.ui.components.Panel
import com.example.bitlab.ui.theme.Accent
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Mono
import com.example.bitlab.ui.theme.ResultColor
import com.example.bitlab.ui.theme.Strings
import com.example.bitlab.ui.theme.TextMuted
import com.example.bitlab.ui.theme.Violet

/** Только разметка: A, B, операция и результат считает [controller]. */
@Composable
fun Level3Screen(controller: Level3Controller) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimens.Screen.SectionSpacing)) {
        Panel(
            title = Strings.OperationTitle,
            trailing = {
                MiniChip(Strings.SwapChip, onClick = controller::swap)
            }
        ) {
            SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                Strings.Operations.forEachIndexed { index, name ->
                    SegmentedButton(
                        selected = controller.op == index,
                        onClick = { controller.selectOp(index) },
                        shape = SegmentedButtonDefaults.itemShape(index, Strings.Operations.size),
                        label = { Text(name, fontFamily = Mono, fontSize = Dimens.FontSize.Medium) }
                    )
                }
            }
            Spacer(Modifier.height(Dimens.Panel.HeaderSpacing))
            Text(
                Strings.operationHint(controller.operationSign),
                color = TextMuted,
                fontSize = Dimens.FontSize.Small
            )
        }

        NumberCard(
            label = "A",
            value = controller.a,
            input = controller.inputA,
            color = Accent,
            onToggleBit = controller::toggleA,
            onRandom = controller::randomA
        )
        NumberCard(
            label = "B",
            value = controller.b,
            input = controller.inputB,
            color = Violet,
            onToggleBit = controller::toggleB,
            onRandom = controller::randomB
        )

        Panel(title = Strings.resultTitle(controller.operationName)) {
            BitGrid(
                value = controller.result,
                onBitClick = {},
                enabled = false,
                compact = true,
                accent = ResultColor
            )
            Spacer(Modifier.height(Dimens.Spacing.P12))
            Row(horizontalArrangement = Arrangement.spacedBy(Dimens.Screen.SectionSpacing)) {
                Text(
                    Strings.resultDec(controller.result),
                    color = ResultColor,
                    fontFamily = Mono,
                    fontSize = Dimens.FontSize.Xmedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    BitMath.hex(controller.result),
                    color = TextMuted,
                    fontFamily = Mono,
                    fontSize = Dimens.FontSize.Body
                )
            }
            Spacer(Modifier.height(Dimens.Spacing.P6))
            Text(
                BitMath.binary(controller.result),
                color = ResultColor,
                fontFamily = Mono,
                fontSize = Dimens.FontSize.Body
            )
            Spacer(Modifier.height(Dimens.Spacing.P6))
            Text(
                Strings.ResultReadOnly,
                color = TextMuted,
                fontSize = Dimens.FontSize.Xsmall
            )
        }
    }
}

@Composable
private fun NumberCard(
    label: String,
    value: Int,
    input: NumberInputController,
    color: Color,
    onToggleBit: (Int) -> Unit,
    onRandom: () -> Unit
) {
    Panel(
        title = Strings.numberTitle(label),
        trailing = {
            MiniChip(Strings.RandomChip, onClick = onRandom, color = color)
        }
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(Dimens.Spacing.P20 + Dimens.Spacing.P6)
                    .clip(RoundedCornerShape(Dimens.Radius.Sm))
                    .background(color.copy(alpha = 0.18f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    label,
                    color = color,
                    fontFamily = Mono,
                    fontSize = Dimens.FontSize.Medium,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.width(Dimens.Spacing.P10))
            CompactValue(value, color, Modifier.weight(1f))
        }

        Spacer(Modifier.height(Dimens.Spacing.P12))
        BitGrid(
            value = value,
            onBitClick = onToggleBit,
            compact = true,
            accent = color
        )
        Spacer(Modifier.height(Dimens.Spacing.P12))
        NumberField(
            text = input.text,
            parsed = input.parsed,
            onTextChange = input::onTextChange,
            onFocusChange = input::onFocusChange,
            label = Strings.numberFieldLabel(label)
        )
    }
}