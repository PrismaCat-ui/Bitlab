package com.example.bitlab.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bitlab.ui.theme.Accent
import com.example.bitlab.ui.theme.Danger
import com.example.bitlab.ui.theme.Dimens
import com.example.bitlab.ui.theme.Mono
import com.example.bitlab.ui.theme.Stroke
import com.example.bitlab.ui.theme.Surface
import com.example.bitlab.ui.theme.SurfaceHigh
import com.example.bitlab.ui.theme.Strings
import com.example.bitlab.ui.theme.TextMuted
import com.example.bitlab.ui.theme.TextPrimary

@Composable
fun SectionTitle(title: String, hint: String? = null) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            title,
            style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 2.sp),
            color = Accent
        )
        if (hint != null) {
            Spacer(Modifier.weight(1f))
            Text(hint, color = TextMuted, fontSize = Dimens.FontSize.Small)
        }
    }
}

@Composable
fun Panel(
    title: String,
    trailing: @Composable (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimens.Radius.Xl),
        colors = CardDefaults.cardColors(containerColor = Surface, contentColor = TextPrimary),
        border = BorderStroke(1.dp, Stroke)
    ) {
        Column(Modifier.padding(Dimens.Panel.Padding)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    title,
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.5.sp),
                    color = TextMuted
                )
                Spacer(Modifier.weight(1f))
                trailing?.invoke()
            }
            Spacer(Modifier.height(Dimens.Panel.HeaderSpacing))
            content()
        }
    }
}

@Composable
fun ActionButton(
    symbol: String,
    caption: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .height(Dimens.Button.Height)
            .clip(RoundedCornerShape(Dimens.Radius.Lg))
            .background(color.copy(alpha = 0.13f))
            .border(1.dp, color.copy(alpha = 0.45f), RoundedCornerShape(Dimens.Radius.Lg))
            .clickable(onClick = onClick)
            .padding(horizontal = Dimens.Spacing.P6, vertical = Dimens.Spacing.P10),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                symbol,
                color = color,
                fontFamily = Mono,
                fontSize = Dimens.Button.SymbolSize,
                fontWeight = FontWeight.Bold,
                maxLines = 1
            )
            Spacer(Modifier.height(Dimens.Spacing.P4))
            Text(
                caption,
                color = color.copy(alpha = 0.85f),
                fontSize = Dimens.Button.CaptionSize,
                maxLines = 1
            )
        }
    }
}

@Composable
fun MiniChip(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    color: Color = Accent
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(Dimens.Radius.Pill))
            .background(if (selected) color.copy(alpha = 0.2f) else SurfaceHigh)
            .border(
                1.dp,
                if (selected) color else Stroke,
                RoundedCornerShape(Dimens.Radius.Pill)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = Dimens.Chip.HPad, vertical = Dimens.Chip.VPad),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text,
            color = if (selected) color else TextMuted,
            fontFamily = Mono,
            fontSize = Dimens.FontSize.Body,
            maxLines = 1
        )
    }
}

@Composable
fun NumberField(
    text: String,
    parsed: Int?,
    onTextChange: (String) -> Unit,
    onFocusChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    label: String = Strings.NumberFieldLabel
) {
    OutlinedTextField(
        value = text,
        onValueChange = onTextChange,
        modifier = modifier
            .fillMaxWidth()
            .onFocusChanged { onFocusChange(it.isFocused) },
        label = { Text(label) },
        singleLine = true,
        isError = parsed == null,
        supportingText = {
            Text(
                if (parsed == null) Strings.NumberFieldError
                else Strings.numberFieldOk(parsed.toUInt().toString()),
                fontSize = Dimens.FontSize.Xsmall
            )
        },
        textStyle = TextStyle(fontFamily = Mono, fontSize = Dimens.FontSize.Large),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Ascii),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = TextPrimary,
            unfocusedTextColor = TextPrimary,
            focusedBorderColor = Accent,
            unfocusedBorderColor = Stroke,
            focusedLabelColor = Accent,
            unfocusedLabelColor = TextMuted,
            cursorColor = Accent,
            errorBorderColor = Danger,
            errorLabelColor = Danger,
            errorTextColor = TextPrimary
        )
    )
}