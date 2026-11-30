package com.example.sorrisomarcado.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = AzulSorriso,
    secondary = AzulSorrisoEscuro,
    tertiary = AzulClaro
)

private val LightColorScheme = lightColorScheme(
    primary = AzulSorriso,
    secondary = AzulSorrisoEscuro,
    tertiary = AzulProfundo,
    background = AzulMuitoClaro
)

@Composable
fun SorrisomarcadoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}