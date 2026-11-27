package com.aman.safety.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.aman.safety.data.AmanStorage
import com.aman.safety.ui.components.AmanBottomBar
import com.aman.safety.ui.components.AmanTopBar
import com.aman.safety.ui.screens.AwarenessScreen
import com.aman.safety.ui.screens.ContactsScreen
import com.aman.safety.ui.screens.HelpDirectoryScreen
import com.aman.safety.ui.screens.HomeScreen
import com.aman.safety.ui.screens.ReportScreen
import com.aman.safety.ui.screens.SettingsScreen
import com.aman.safety.ui.screens.SosScreen

sealed class AmanRoute(val route: String, val titleAr: String) {
    data object Home : AmanRoute("home", "أمان")
    data object Sos : AmanRoute("sos", "نداء الطوارئ SOS")
    data object Contacts : AmanRoute("contacts", "جهات الاتصال الموثوقة")
    data object Report : AmanRoute("report", "بلاغ سري")
    data object Help : AmanRoute("help", "دليل المساعدة")
    data object Awareness : AmanRoute("awareness", "التوعية والأمان")
    data object Settings : AmanRoute("settings", "الإعدادات والخصوصية")
}

@Composable
fun AmanAppRoot() {
    val context = LocalContext.current
    val storage = remember { AmanStorage(context) }

    var contacts by remember { mutableStateOf(storage.getContacts()) }
    var reports by remember { mutableStateOf(storage.getReports()) }
    var helpEntries by remember { mutableStateOf(storage.getHelpEntries()) }
    var settings by remember { mutableStateOf(storage.getSettings()) }

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val currentTitle = when (currentRoute) {
        AmanRoute.Sos.route -> AmanRoute.Sos.titleAr
        AmanRoute.Contacts.route -> AmanRoute.Contacts.titleAr
        AmanRoute.Report.route -> AmanRoute.Report.titleAr
        AmanRoute.Help.route -> AmanRoute.Help.titleAr
        AmanRoute.Awareness.route -> AmanRoute.Awareness.titleAr
        AmanRoute.Settings.route -> AmanRoute.Settings.titleAr
        else -> AmanRoute.Home.titleAr
    }

    val isTopLevelTab = currentRoute in setOf(
        AmanRoute.Home.route,
        AmanRoute.Contacts.route,
        AmanRoute.Help.route,
        AmanRoute.Awareness.route
    )

    fun navigateToTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        topBar = {
            AmanTopBar(
                title = currentTitle,
                showBackButton = !isTopLevelTab,
                onBackClick = { navController.popBackStack() },
                showSettingsButton = currentRoute != AmanRoute.Settings.route,
                onSettingsClick = { navController.navigate(AmanRoute.Settings.route) }
            )
        },
        bottomBar = {
            if (isTopLevelTab) {
                AmanBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = { route -> navigateToTopLevel(route) }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = AmanRoute.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(AmanRoute.Home.route) {
                HomeScreen(
                    contactsCount = contacts.size,
                    onSosClick = { navController.navigate(AmanRoute.Sos.route) },
                    onContactsClick = { navigateToTopLevel(AmanRoute.Contacts.route) },
                    onReportClick = { navController.navigate(AmanRoute.Report.route) },
                    onHelpClick = { navigateToTopLevel(AmanRoute.Help.route) },
                    onAwarenessClick = { navigateToTopLevel(AmanRoute.Awareness.route) },
                    onSettingsClick = { navController.navigate(AmanRoute.Settings.route) }
                )
            }

            composable(AmanRoute.Sos.route) {
                SosScreen(
                    contacts = contacts,
                    settings = settings,
                    onManageContactsClick = { navigateToTopLevel(AmanRoute.Contacts.route) }
                )
            }

            composable(AmanRoute.Contacts.route) {
                ContactsScreen(
                    contacts = contacts,
                    onSaveContacts = { updated ->
                        contacts = updated
                        storage.saveContacts(updated)
                    }
                )
            }

            composable(AmanRoute.Report.route) {
                ReportScreen(
                    reports = reports,
                    settings = settings,
                    onSaveReports = { updated ->
                        reports = updated
                        storage.saveReports(updated)
                    }
                )
            }

            composable(AmanRoute.Help.route) {
                HelpDirectoryScreen(
                    entries = helpEntries,
                    onSaveEntries = { updated ->
                        helpEntries = updated
                        storage.saveHelpEntries(updated)
                    }
                )
            }

            composable(AmanRoute.Awareness.route) {
                AwarenessScreen()
            }

            composable(AmanRoute.Settings.route) {
                SettingsScreen(
                    settings = settings,
                    onUpdateSettings = { updated ->
                        settings = updated
                        storage.saveSettings(updated)
                    },
                    onClearAllData = {
                        storage.clearAllLocalData()
                        contacts = storage.getContacts()
                        reports = storage.getReports()
                        helpEntries = storage.getHelpEntries()
                        settings = storage.getSettings()
                    }
                )
            }
        }
    }
}
