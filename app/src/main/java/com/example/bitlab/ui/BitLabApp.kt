package com.example.bitlab.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitlab.presentation.Level1Controller
import com.example.bitlab.presentation.Level2Controller
import com.example.bitlab.presentation.Level3Controller
import com.example.bitlab.ui.screens.Level1Screen
import com.example.bitlab.ui.screens.Level2Screen
import com.example.bitlab.ui.screens.Level3Screen
import com.example.bitlab.ui.theme.Accent
import com.example.bitlab.ui.theme.Bg
import com.example.bitlab.ui.theme.BgDeep
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Strings
import com.example.bitlab.ui.theme.TextMuted
import com.example.bitlab.ui.theme.TextPrimary

@Composable
fun BitLabApp() {
    var level by remember { mutableIntStateOf(0) }
    val level1 = remember { Level1Controller() }
    val level2 = remember { Level2Controller() }
    val level3 = remember { Level3Controller() }
    val scrollState = rememberScrollState()

    LaunchedEffect(level) { scrollState.scrollTo(0) }

    Box(
        Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(listOf(Bg, BgDeep)))
    ) {
        GridBackdrop()

        Column(
            Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.systemBars)
                .padding(horizontal = Dimens.Screen.OuterPadding)
        ) {
            BrandHeader()
            Spacer(Modifier.height(Dimens.Screen.HeaderGap))
            LevelTabs(level) { level = it }
            Spacer(Modifier.height(Dimens.Screen.TabsGap))

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(bottom = Dimens.Screen.BottomPadding),
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(
                    Dimens.Screen.SectionSpacing
                )
            ) {
                when (level) {
                    0 -> Level1Screen(level1)
                    1 -> Level2Screen(level2)
                    else -> Level3Screen(level3)
                }
            }
        }
    }
}

@Composable
private fun GridBackdrop() {
    Canvas(Modifier.fillMaxSize()) {
        val step = Dimens.Spacing.P20.toPx() + Dimens.Spacing.P8.toPx()
        var x = 0f
        while (x < size.width) {
            drawLine(Color(0x0AFFFFFF), Offset(x, 0f), Offset(x, size.height))
            x += step
        }
        var y = 0f
        while (y < size.height) {
            drawLine(Color(0x0AFFFFFF), Offset(0f, y), Offset(size.width, y))
            y += step
        }
        drawCircle(
            Color(0x12245CFF),
            radius = size.minDimension * 0.42f,
            center = Offset(size.width, 0f)
        )
        drawCircle(
            Color(0x0F4DE1C1),
            radius = size.minDimension * 0.32f,
            center = Offset(0f, size.height)
        )
    }
}

@Composable
private fun BrandHeader() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            Modifier
                .size(Dimens.Spacing.P12)
                .clip(RoundedCornerShape(Dimens.Radius.Xs))
                .background(Accent)
        )
        Spacer(Modifier.width(Dimens.Spacing.P10))
        Text(
            Strings.AppName,
            style = MaterialTheme.typography.titleLarge.copy(
                letterSpacing = 3.sp,
                fontWeight = FontWeight.ExtraBold
            ),
            color = TextPrimary
        )
        Spacer(Modifier.width(Dimens.Spacing.P8))
        Text(Strings.AppTagline, color = TextMuted, fontSize = Dimens.FontSize.Body)
    }
}

@Composable
private fun LevelTabs(selected: Int, onSelect: (Int) -> Unit) {
    val items = Strings.Tabs
    SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
        items.forEachIndexed { index, label ->
            SegmentedButton(
                selected = selected == index,
                onClick = { onSelect(index) },
                shape = SegmentedButtonDefaults.itemShape(index, items.size),
                label = { Text(label, fontSize = Dimens.FontSize.Body, maxLines = 1) }
            )
        }
    }
}