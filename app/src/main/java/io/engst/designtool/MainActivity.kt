package io.engst.designtool

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import io.engst.designtool.ui.screen.ColorSchemeScreen
import io.engst.designtool.ui.screen.TypographyScreen
import io.engst.designtool.ui.screen.WidgetsScreen
import io.engst.designtool.ui.theme.DesignToolTheme

private enum class BottomTab { Typography, Colors, Widgets }

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var dark by rememberSaveable { mutableStateOf(false) }
            var dynamic by rememberSaveable { mutableStateOf(true) }
            var tab by rememberSaveable { mutableStateOf(BottomTab.Colors) }

            DesignToolTheme(darkTheme = dark, dynamicColor = dynamic) {
                // Update status bar color and icons when theme changes
                val view = LocalView.current
                val colorScheme = MaterialTheme.colorScheme
                DisposableEffect(dark, dynamic, colorScheme) {
                    val window = (view.context as? ComponentActivity)?.window
                    if (window != null) {
                        // Use surface color to match Material 3 edge-to-edge guidance
                        window.statusBarColor = colorScheme.surface.toArgb()
                        val insetsController = WindowCompat.getInsetsController(window, view)
                        // Light status bar icons/text when on light background -> true
                        insetsController.isAppearanceLightStatusBars = !dark
                    }
                    onDispose { }
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(
                            title = { Text("DesignTool") },
                            actions = {
                                TextButton(onClick = { dynamic = !dynamic }) {
                                    Text(if (dynamic) "Dynamic" else "Static")
                                }
                                TextButton(onClick = { dark = !dark }) {
                                    Text(if (dark) "Dark" else "Light")
                                }
                            }
                        )
                    },
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = tab == BottomTab.Typography,
                                onClick = { tab = BottomTab.Typography },
                                icon = { Text("Aa") },
                                label = { Text("Typography") }
                            )
                            NavigationBarItem(
                                selected = tab == BottomTab.Colors,
                                onClick = { tab = BottomTab.Colors },
                                icon = { Text("🎨") },
                                label = { Text("Colors") }
                            )
                            NavigationBarItem(
                                selected = tab == BottomTab.Widgets,
                                onClick = { tab = BottomTab.Widgets },
                                icon = { Text("▦") },
                                label = { Text("Widgets") }
                            )
                        }
                    }
                ) { innerPadding ->
                    val modifier = Modifier.padding(innerPadding)
                    when (tab) {
                        BottomTab.Typography -> TypographyScreen(modifier)
                        BottomTab.Colors -> ColorSchemeScreen(modifier)
                        BottomTab.Widgets -> WidgetsScreen(modifier)
                    }
                }
            }
        }
    }
}

