package com.example.unimarket

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.lifecycleScope
import com.example.unimarket.presentation.navigation.AppNavGraph
import com.example.unimarket.presentation.viewmodel.ListingViewModel
import com.example.unimarket.presentation.viewmodel.ProfileViewModel
import com.example.unimarket.ui.theme.UniMarketTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {

        val splashScreen = installSplashScreen()

        var keepSplash = true

        splashScreen.setKeepOnScreenCondition {
            keepSplash
        }

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        lifecycleScope.launch {

            delay(1000)

            keepSplash = false
        }

        setContent {

            UniMarketTheme {

                val viewModel: ListingViewModel = hiltViewModel()
                val profileViewModel: ProfileViewModel = hiltViewModel()

                AppNavGraph(
                    viewModel,
                    profileViewModel
                )

            }
        }
    }
}