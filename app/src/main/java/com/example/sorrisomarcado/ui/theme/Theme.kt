
package com.example.sorrisomarcado.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = VerdeMenta,
    onPrimary = VerdePetroleoEscuro,
    secondary = VerdeSecundario,
    onSecondary = Branco,
    tertiary = VerdeMenta,
    background = VerdePetroleoEscuro,
    onBackground = Branco,
    surface = VerdePetroleoEscuro,
    onSurface = Branco
)

private val LightColorScheme = lightColorScheme(
    primary = VerdePetroleo,
    onPrimary = Branco,
    secondary = VerdeSecundario,
    onSecondary = Branco,
    tertiary = VerdeMenta,
    background = FundoPrincipal,
    onBackground = TextoPrincipal,
    surface = Branco,
    onSurface = TextoPrincipal,
    outline = Borda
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
