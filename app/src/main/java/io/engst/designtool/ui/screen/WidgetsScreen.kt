package io.engst.designtool.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.InputChip
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun WidgetsScreen(modifier: Modifier = Modifier) {
    val samples = widgetSamples()
    LazyVerticalStaggeredGrid(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        columns = StaggeredGridCells.Adaptive(minSize = 160.dp),
        verticalItemSpacing = 12.dp,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(samples) { item ->
            Box(Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
                item()
            }
        }
    }
}

typealias WidgetSample = @Composable () -> Unit

@Composable
private fun widgetSamples(): List<WidgetSample> = listOf(
    // Buttons
    { Button(onClick = {}) { Text("Button") } },
    { FilledTonalButton(onClick = {}) { Text("FilledTonal") } },
    { OutlinedButton(onClick = {}) { Text("Outlined") } },
    { ElevatedButton(onClick = {}) { Text("Elevated") } },
    { TextButton(onClick = {}) { Text("TextButton") } },
    { IconButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = "Add") } },
    { FilledIconButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = "Add") } },
    { OutlinedIconButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = "Add") } },
    { FilledTonalIconButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = "Add") } },

    // Chips
    { AssistChip(onClick = {}, label = { Text("AssistChip") }) },
    { FilterChip(selected = true, onClick = {}, label = { Text("FilterChip") }) },
    { InputChip(selected = false, onClick = {}, label = { Text("InputChip") }) },
    { SuggestionChip(onClick = {}, label = { Text("SuggestionChip") }) },

    // Cards
    { Card { Box(Modifier.padding(12.dp), contentAlignment = Alignment.Center) { Text("Card") } } },
    {
        ElevatedCard {
            Box(
                Modifier.padding(12.dp),
                contentAlignment = Alignment.Center
            ) { Text("ElevatedCard") }
        }
    },
    {
        OutlinedCard {
            Box(
                Modifier.padding(12.dp),
                contentAlignment = Alignment.Center
            ) { Text("OutlinedCard") }
        }
    },

    // Text fields (controlled state per item)
    {
        var tf by remember { mutableStateOf(TextFieldValue("TextField")) }
        TextField(value = tf, onValueChange = { tf = it }, singleLine = true)
    },
    {
        var otf by remember { mutableStateOf("Outlined") }
        OutlinedTextField(value = otf, onValueChange = { otf = it }, singleLine = true)
    },

    // Selection
    {
        var checked by remember { mutableStateOf(true) }
        Checkbox(checked = checked, onCheckedChange = { checked = it })
    },
    {
        var checked by remember { mutableStateOf(true) }
        Switch(checked = checked, onCheckedChange = { checked = it })
    },
    {
        var selected by remember { mutableStateOf(true) }
        RadioButton(selected = selected, onClick = { selected = !selected })
    },
    {
        var state by remember { mutableStateOf(ToggleableState.Indeterminate) }
        TriStateCheckbox(state = state, onClick = {
            state = when (state) {
                ToggleableState.Off -> ToggleableState.On
                ToggleableState.On -> ToggleableState.Indeterminate
                ToggleableState.Indeterminate -> ToggleableState.Off
                else -> ToggleableState.Off
            }
        })
    },
    {
        var value by remember { mutableStateOf(0.3f) }
        Slider(value = value, onValueChange = { value = it })
    },

    // Progress
    { CircularProgressIndicator() },
    { LinearProgressIndicator(progress = { 0.6f }) },

    // FABs
    { FloatingActionButton(onClick = {}) { Icon(Icons.Default.Add, contentDescription = "FAB") } },
    {
        ExtendedFloatingActionButton(
            onClick = {},
            icon = { Icon(Icons.Default.Add, null) },
            text = { Text("Extended FAB") })
    },

    // Tabs (simple representation)
    {
        var index by remember { mutableStateOf(0) }
        TabRow(selectedTabIndex = index) {
            Tab(selected = index == 0, onClick = { index = 0 }, text = { Text("Tab 1") })
            Tab(selected = index == 1, onClick = { index = 1 }, text = { Text("Tab 2") })
        }
    },

    // Badges
    {
        BadgedBox(badge = { Badge { Text("3") } }) {
            Icon(Icons.Default.Add, contentDescription = null)
        }
    },

    // Snackbars (host preview sample)
    {
        val hostState = remember { SnackbarHostState() }
        LaunchedEffect(Unit) {
            hostState.showSnackbar("Hello Snackbar", withDismissAction = true)
        }
        SnackbarHost(hostState)
    }
)
