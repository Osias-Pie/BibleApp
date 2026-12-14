package com.isgg.bibleapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.isgg.bibleapp.data.local.BibleDatabase
import com.isgg.bibleapp.data.local.importation.BibleDatabaseImporter
import com.isgg.bibleapp.navigation.AppNavigation
import com.isgg.bibleapp.ui.theme.BibleAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = BibleDatabase.getInstance(this)
        lifecycleScope.launch {
            BibleDatabaseImporter.populateDatabaseIfEmpty(this@MainActivity, database)
        }

        setContent {
            BibleAppTheme {
                AppNavigation()
            }
        }
    }
}
