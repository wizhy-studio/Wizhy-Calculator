package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.di.AppContainer
import com.example.ui.calculator.CalculatorScreen
import com.example.ui.calculator.CalculatorViewModel
import com.example.ui.converter.ConverterScreen
import com.example.ui.converter.ConverterViewModel
import com.example.ui.history.HistoryScreen
import com.example.ui.history.HistoryViewModel
import com.example.ui.settings.SettingsScreen
import com.example.ui.settings.SettingsViewModel
import com.example.ui.theme.WizhyTheme
import com.example.ui.tools.ToolsScreen
import com.example.ui.tools.ToolsViewModel

/**
 * Adaptive 5-destination navigation shell.
 * Uses Bottom NavigationBar on compact widths (<600dp) and NavigationRail on expanded widths,
 * preserving active tab state across switches.
 */
@Composable
fun WizhyAppShell(
  appContainer: AppContainer,
  modifier: Modifier = Modifier,
  navController: NavHostController = rememberNavController(),
) {
  val navBackStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = navBackStackEntry?.destination
  val destinations = WizhyDestination.entries

  val calculatorViewModel: CalculatorViewModel =
    viewModel(
      factory =
        CalculatorViewModel.provideFactory(
          historyRepository = appContainer.historyRepository,
          preferencesRepository = appContainer.preferencesRepository,
        ),
    )
  val converterViewModel: ConverterViewModel =
    viewModel(
      factory =
        ConverterViewModel.provideFactory(
          historyRepository = appContainer.historyRepository,
          preferencesRepository = appContainer.preferencesRepository,
        ),
    )
  val toolsViewModel: ToolsViewModel =
    viewModel(
      factory =
        ToolsViewModel.provideFactory(
          historyRepository = appContainer.historyRepository,
          preferencesRepository = appContainer.preferencesRepository,
        ),
    )
  val historyViewModel: HistoryViewModel =
    viewModel(factory = HistoryViewModel.provideFactory(appContainer.historyRepository))
  val settingsViewModel: SettingsViewModel =
    viewModel(
      factory =
        SettingsViewModel.provideFactory(
          preferencesRepository = appContainer.preferencesRepository,
          historyRepository = appContainer.historyRepository,
        ),
    )

  fun navigateTo(destination: WizhyDestination) {
    navController.navigate(destination.route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = modifier.fillMaxSize()) {
    val useNavRail = maxWidth >= 600.dp

    Scaffold(
      containerColor = MaterialTheme.colorScheme.background,
      bottomBar = {
        if (!useNavRail) {
          NavigationBar(
            containerColor = WizhyTheme.colors.glassSurface,
            tonalElevation = 0.dp,
          ) {
            destinations.forEach { dest ->
              val selected =
                currentDestination?.hierarchy?.any { it.route == dest.route } == true
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTo(dest) },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = dest.label,
                  )
                },
                label = {
                  Text(
                    text = dest.label,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
                colors =
                  NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = WizhyTheme.colors.operatorKey,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  ),
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (useNavRail) {
          NavigationRail(
            modifier = Modifier.fillMaxHeight(),
            containerColor = WizhyTheme.colors.glassSurface,
          ) {
            destinations.forEach { dest ->
              val selected =
                currentDestination?.hierarchy?.any { it.route == dest.route } == true
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTo(dest) },
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = dest.label,
                  )
                },
                label = {
                  Text(
                    text = dest.label,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                  )
                },
                colors =
                  NavigationRailItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    indicatorColor = WizhyTheme.colors.operatorKey,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                  ),
              )
            }
          }
        }

        NavHost(
          navController = navController,
          startDestination = WizhyDestination.CALCULATE.route,
          modifier = Modifier.weight(1f).fillMaxHeight(),
        ) {
          composable(WizhyDestination.CALCULATE.route) {
            CalculatorScreen(viewModel = calculatorViewModel)
          }
          composable(WizhyDestination.CONVERT.route) {
            ConverterScreen(viewModel = converterViewModel)
          }
          composable(WizhyDestination.TOOLS.route) { ToolsScreen(viewModel = toolsViewModel) }
          composable(WizhyDestination.HISTORY.route) {
            HistoryScreen(
              viewModel = historyViewModel,
              onReuseExpression = { expr ->
                calculatorViewModel.reuseExpression(expr)
                navigateTo(WizhyDestination.CALCULATE)
              },
            )
          }
          composable(WizhyDestination.SETTINGS.route) {
            SettingsScreen(viewModel = settingsViewModel)
          }
        }
      }
    }
  }
}
