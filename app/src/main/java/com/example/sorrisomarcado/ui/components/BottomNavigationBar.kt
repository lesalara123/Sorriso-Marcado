package com.example.sorrisomarcado.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

enum class MainDestination(
    val label: String
) {
    Agenda("Agenda"),
    Pacientes("Pacientes"),
    Dentistas("Dentistas"),
    Mais("Mais")
}

@Composable
fun BottomNavigationBar(
    selectedDestination: MainDestination,
    onDestinationSelected: (MainDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 8.dp,
        tonalElevation = 2.dp
    ) {
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            tonalElevation = 0.dp
        ) {
            MainDestination.entries.forEach { destination ->
                val isSelected = selectedDestination == destination
                NavigationBarItem(
                    selected = isSelected,
                    onClick = {
                        onDestinationSelected(destination)
                    },
                    icon = {
                        when (destination) {
                            MainDestination.Agenda -> Icon(
                                imageVector = Icons.Default.DateRange,
                                contentDescription = destination.label
                            )

                            MainDestination.Pacientes -> Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = destination.label
                            )

                            MainDestination.Dentistas -> Icon(
                                imageVector = Icons.Default.Face,
                                contentDescription = destination.label
                            )

                            MainDestination.Mais -> Icon(
                                imageVector = Icons.Default.Menu,
                                contentDescription = destination.label
                            )
                        }
                    },
                    label = {
                        Text(
                            text = destination.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (isSelected) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                )
            }
        }
    }
}
