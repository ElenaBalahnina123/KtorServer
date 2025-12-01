package com.slobozhaninova.ktorserver

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.slobozhaninova.ktorserver.ui.theme.KtorServerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KtorServerTheme {
                val viewModel: LoginViewModel = hiltViewModel()
                val loginResult by viewModel.loginResult.collectAsState()
                MainScreen(
                    loginResult = loginResult,
                    onClickSign = viewModel::login
                )
            }
        }
    }
}
