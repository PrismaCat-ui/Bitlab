package com.example.bitlab.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(Dimens.Radius.Sm),
    small      = RoundedCornerShape(Dimens.Radius.Md),
    medium     = RoundedCornerShape(Dimens.Radius.Lg),
    large      = RoundedCornerShape(Dimens.Radius.Xl),
    extraLarge = RoundedCornerShape(Dimens.Radius.Xxl)
)