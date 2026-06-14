package com.example.a206720_jiazhu_izwan_project2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val WellTrackColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = BlueOnPrimary,
    secondary = BlueSecondary,
    onSecondary = BlueOnSecondary,
    background = AppBackgroundLight,
    onBackground = AppOnBackground,
    surface = AppSurface,
    onSurface = AppOnSurface
)

@Composable
fun WellTrackTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = WellTrackColorScheme,
        typography = Typography(),
        content = content
    )
}