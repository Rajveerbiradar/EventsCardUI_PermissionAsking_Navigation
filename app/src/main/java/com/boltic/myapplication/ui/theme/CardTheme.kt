package com.boltic.myapplication.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun CardTheme(
    content : @Composable () -> Unit
) {

    val customTypography = TheTypography()

    CompositionLocalProvider(
        cardTypography provides customTypography
    ){
        content()
    }
}

