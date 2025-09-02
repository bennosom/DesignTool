package io.engst.designtool.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ColorSchemeScreen(modifier: Modifier = Modifier) {
    val cs = MaterialTheme.colorScheme
    val entries = listOf(
        "primary" to cs.primary,
        "primaryContainer" to cs.primaryContainer,
        "inversePrimary" to cs.inversePrimary,

        "secondary" to cs.secondary,
        "secondaryContainer" to cs.secondaryContainer,

        "tertiary" to cs.tertiary,
        "tertiaryContainer" to cs.tertiaryContainer,

        "error" to cs.error,
        "errorContainer" to cs.errorContainer,

        "background" to cs.background,
        "surface" to cs.surface,
        "surfaceVariant" to cs.surfaceVariant,
        "surfaceContainer" to cs.surfaceContainer,
        "surfaceContainerHigh" to cs.surfaceContainerHigh,
        "surfaceContainerHighest" to cs.surfaceContainerHighest,
        "surfaceContainerLow" to cs.surfaceContainerLow,
        "surfaceContainerLowest" to cs.surfaceContainerLowest,
        "surfaceBright" to cs.surfaceBright,
        "surfaceDim" to cs.surfaceDim,

        "outline" to cs.outline,
        "outlineVariant" to cs.outlineVariant,
        "inverseSurface" to cs.inverseSurface,
        "scrim" to cs.scrim,
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Color Scheme", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(entries) { (name, color) ->
                ColorRow(name = name, color = color)
            }
        }
    }
}

@Composable
private fun ColorRow(name: String, color: Color) {
    // Use the provided color as background and derive appropriate on-color for text when possible.
    val cs = MaterialTheme.colorScheme
    val onColor = when (name) {
        "primary" -> cs.onPrimary
        "primaryContainer" -> cs.onPrimaryContainer
        "secondary" -> cs.onSecondary
        "secondaryContainer" -> cs.onSecondaryContainer
        "tertiary" -> cs.onTertiary
        "tertiaryContainer" -> cs.onTertiaryContainer
        "error" -> cs.onError
        "errorContainer" -> cs.onErrorContainer
        "background" -> cs.onBackground
        "surface" -> cs.onSurface
        "surfaceVariant" -> cs.onSurfaceVariant
        "surfaceContainer" -> cs.onSurface
        "surfaceContainerHigh" -> cs.onSurface
        "surfaceContainerHighest" -> cs.onSurface
        "surfaceContainerLow" -> cs.onSurface
        "surfaceContainerLowest" -> cs.onSurface
        "surfaceBright" -> cs.onSurface
        "surfaceDim" -> cs.onSurface
        "outline" -> cs.onSurface
        "outlineVariant" -> cs.onSurface
        "inverseSurface" -> cs.inverseOnSurface
        else -> Color.Magenta
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(color)
            .padding(12.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
            color = onColor
        )
    }
}
