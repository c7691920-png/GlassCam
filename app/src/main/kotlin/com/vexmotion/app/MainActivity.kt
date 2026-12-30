package com.vexmotion.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.vexmotion.app.dashboard.DashboardScreen
import com.vexmotion.editor.EditorScreen
import com.vexmotion.uicomponents.VexTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val crashStore = CrashHandler.store(application)
        setContent {
            VexTheme {
                // laporan crash sesi sebelumnya (bila ada): tawarkan untuk dibagikan
                var crash by remember { mutableStateOf(crashStore.read()) }
                crash?.let { report ->
                    CrashDialog(report, onShare = { shareCrashReport(this@MainActivity, report) }, onDismiss = { crashStore.clear(); crash = null })
                }
                val nav = rememberNavController()
                NavHost(nav, startDestination = "dashboard") {
                    composable("dashboard") {
                        DashboardScreen(onOpen = { id -> nav.navigate("editor/$id") })
                    }
                    composable(
                        "editor/{projectId}",
                        arguments = listOf(navArgument("projectId") { type = NavType.StringType }),
                    ) {
                        EditorScreen(onBack = { nav.popBackStack() })
                    }
                }
            }
        }
    }
}
