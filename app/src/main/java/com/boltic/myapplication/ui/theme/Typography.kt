package com.boltic.myapplication.ui.theme

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.boltic.myapplication.R

val DMSans = FontFamily(
    Font(R.font.dm_sans__regular , FontWeight.Normal),
    Font(R.font.dm_sans__semi_bold, FontWeight.SemiBold)
)

data class TheTypography(
    val cardTitle : TextStyle =  TextStyle(
        fontFamily = DMSans,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        letterSpacing = (-0.5).sp,
        color = Color.Black
    ),

    val cardSubTitle : TextStyle = TextStyle(
        fontFamily = DMSans,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        color = Color(0xFF808080)
    )
)

val cardTypography = staticCompositionLocalOf{
    TheTypography();
}