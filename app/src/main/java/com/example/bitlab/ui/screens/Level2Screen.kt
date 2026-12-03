package com.example.bitlab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.example.bitlab.presentation.Level2Controller
import com.example.bitlab.ui.components.ActionButton
import com.example.bitlab.ui.components.BitGrid
import com.example.bitlab.ui.components.MiniChip
import com.example.bitlab.ui.components.NumberField
import com.example.bitlab.ui.components.Panel
import com.example.bitlab.ui.components.SectionTitle
import com.example.bitlab.ui.components.ValueDisplay
import com.example.bitlab.ui.theme.Accent
import com.example.bitlab.ui.theme.Amber
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Mono
import com.example.bitlab.ui.theme.Strings
import com.example.bitlab.ui.theme.TextMuted
import com.example.bitlab.ui.theme.Violet

/** Только разметка: сдвиги, ввод и состояние живут в [controller]. */
@Composable
fun Level2Screen(controller: Level2Controller) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimens.Screen.SectionSpacing)) {
        ValueDisplay(controller.value)

        SectionTitle(Strings.Level2BitsTitle, Strings.Level2BitsHint)
        Panel(Strings.Level2GridTitle) {
            BitGrid(
                value = controller.value,
                onBitClick = controller::onBitClick
            )
        }

        Panel(Strings.ShiftTitle) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    Strings.ShiftStep,
                    color = TextMuted,
                    fontSize = Dimens.FontSize.Body
                )
                Spacer(Modifier.weight(1f))
                MiniChip(Strings.ShiftMinus, onClick = { controller.changeShift(-1) })
                Spacer(Modifier.width(Dimens.Spacing.P10))
                Text(
                    controller.shift.toString(),
                    color = Accent,
                    fontFamily = Mono,
                    fontSize = Dimens.FontSize.Display,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.width(Dimens.Spacing.P10))
                MiniChip(Strings.ShiftPlus, onClick = { controller.changeShift(1) })
            }

            Spacer(Modifier.height(Dimens.Panel.HeaderSpacing))
            Row(horizontalArrangement = Arrangement.spacedBy(Dimens.Screen.ChipSpacing)) {
                for (step in listOf(1, 4, 8, 16)) {
                    MiniChip(
                        text = step.toString(),
                        onClick = { controller.updateShift(step) },
                        selected = controller.shift == step
                    )
                }
            }

            Spacer(Modifier.height(Dimens.Spacing.P12))
            Row(horizontalArrangement = Arrangement.spacedBy(Dimens.Screen.RowSpacing)) {
                ActionButton(
                    symbol = "<<",
                    caption = Strings.ShiftLeft,
                    color = Accent,
                    modifier = Modifier.weight(1f),
                    onClick = controller::shiftLeft
                )
                ActionButton(
                    symbol = ">>",
                    caption = Strings.ShiftArithRight,
                    color = Amber,
                    modifier = Modifier.weight(1f),
                    onClick = controller::shiftArithmeticRight
                )
                ActionButton(
                    symbol = ">>>",
                    caption = Strings.ShiftLogicRight,
                    color = Violet,
                    modifier = Modifier.weight(1f),
                    onClick = controller::shiftLogicalRight
                )
            }

            Spacer(Modifier.height(Dimens.Spacing.P8))
            Text(
                Strings.ShiftExplanation,
                color = TextMuted,
                fontSize = Dimens.FontSize.Small
            )
        }

        Panel(Strings.InputTitle) {
            NumberField(
                text = controller.input.text,
                parsed = controller.input.parsed,
                onTextChange = controller.input::onTextChange,
                onFocusChange = controller.input::onFocusChange
            )
            Spacer(Modifier.height(Dimens.Panel.HeaderSpacing))
            Row(horizontalArrangement = Arrangement.spacedBy(Dimens.Screen.ChipSpacing)) {
                for (preset in Strings.Presets) {
                    MiniChip(preset, onClick = { controller.applyPreset(preset) })
                }
            }
        }
    }
}