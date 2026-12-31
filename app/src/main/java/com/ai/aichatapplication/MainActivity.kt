package com.ai.aichatapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ai.aichatapplication.presentation.viewmodel.ChatViewModel
import com.ai.aichatapplication.ui.screens.ChatScreen
import com.ai.aichatapplication.ui.screens.SupportScreen
import com.ai.aichatapplication.ui.theme.AIChatApplicationTheme

/**
 * Navigation destination enum representing the top-level screens in the AI Chat Application.
 */
enum class AppScreen {
    /**
     * Support welcome and contact screen matching Screenshot 1.
     */
    SUPPORT,

    /**
     * Interactive AI Chat conversation screen with NOVA matching Screenshot 2.
     */
    CHAT
}

/**
 * Main Activity host for the Jetpack Compose AI Chat Application.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AIChatApplicationTheme {
                AIChatAppRoot()
            }
        }
    }
}

/**
 * Main application composable container handling screen transitions and ViewModel binding.
 *
 * @param viewModel ViewModel instance managing chat state and business logic execution.
 */
@Composable
fun AIChatAppRoot(
    viewModel: ChatViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()
    var currentScreen by remember { mutableStateOf(AppScreen.CHAT) }

    Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
        when (screen) {
            AppScreen.SUPPORT -> {
                SupportScreen(
                    onContactLiveChatClick = { currentScreen = AppScreen.CHAT },
                    onBackClick = { /* Top-level back action */ }
                )
            }
            AppScreen.CHAT -> {
                ChatScreen(
                    uiState = uiState,
                    onInputTextChanged = viewModel::onInputTextChanged,
                    onSendMessage = viewModel::onSendMessage,
                    onBackClick = { currentScreen = AppScreen.SUPPORT },
                    onOptionsClick = viewModel::onResetConversation,
                    onErrorDismissed = viewModel::onClearError
                )
            }
        }
    }
}
