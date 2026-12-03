package com.example.bitlab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.bitlab.presentation.Level1Controller
import com.example.bitlab.ui.components.ActionButton
import com.example.bitlab.ui.components.BitGrid
import com.example.bitlab.ui.components.MiniChip
import com.example.bitlab.ui.components.Panel
import com.example.bitlab.ui.components.SectionTitle
import com.example.bitlab.ui.components.ValueDisplay
import com.example.bitlab.ui.theme.Amber
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Strings
import com.example.bitlab.ui.theme.TextMuted
import com.example.bitlab.ui.theme.Violet

/** Только разметка: все решения принимает [controller]. */
@Composable
fun Level1Screen(controller: Level1Controller) {
    Column(verticalArrangement = Arrangement.spacedBy(Dimens.Screen.SectionSpacing)) {
        ValueDisplay(controller.value)

        SectionTitle(Strings.Level1BitsTitle, Strings.Level1BitsHint)
        Panel(Strings.Level1GridTitle) {
            BitGrid(
                value = controller.value,
                onBitClick = controller::onBitClick
            )
            Spacer(Modifier.height(Dimens.Panel.HeaderSpacing))
            Row(horizontalArrangement = Arrangement.spacedBy(Dimens.Screen.ChipSpacing)) {
                MiniChip(
                    Strings.onesCount(controller.countOnes()),
                    onClick = {}
                )
                MiniChip(Strings.BitHint, onClick = {})
            }
        }

        Row(horizontalArrangement = Arrangement.spacedBy(Dimens.Screen.RowSpacing)) {
            ActionButton(
                symbol = "↺",
                caption = Strings.Reset,
                color = TextMuted,
                modifier = Modifier.weight(1f),
                onClick = controller::reset
            )
            ActionButton(
                symbol = "◆",
                caption = Strings.Random,
                color = Violet,
                modifier = Modifier.weight(1f),
                onClick = controller::randomize
            )
            ActionButton(
                symbol = "!",
                caption = Strings.Not,
                color = Amber,
                modifier = Modifier.weight(1f),
                onClick = controller::invert
            )
        }
    }
}