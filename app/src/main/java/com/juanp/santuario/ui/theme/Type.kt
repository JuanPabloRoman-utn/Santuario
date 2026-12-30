package com.juanp.santuario.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.juanp.santuario.R

val Sekuya = FontFamily(
    Font(
        resId = R.font.sekuya_regular,
        weight = FontWeight.Normal
    )
)

val Typography = Typography(

    bodyLarge = TextStyle(
        fontFamily = Sekuya,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),

    titleLarge = TextStyle(
        fontFamily = Sekuya,
        fontWeight = FontWeight.Normal,
        fontSize = 28.sp,
        lineHeight = 34.sp
    ),

    headlineLarge = TextStyle(
        fontFamily = Sekuya,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 38.sp
    ),

    labelLarge = TextStyle(
        fontFamily = Sekuya,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 20.sp
    )
)