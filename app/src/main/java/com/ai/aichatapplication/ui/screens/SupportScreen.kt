package com.ai.aichatapplication.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import com.ai.aichatapplication.ui.components.BottomNavBar
import com.ai.aichatapplication.ui.components.SupportContentBlock
import com.ai.aichatapplication.ui.components.SupportTopBar
import com.ai.aichatapplication.ui.theme.AIChatApplicationTheme
import com.ai.aichatapplication.ui.theme.ChatBackgroundGradientEnd
import com.ai.aichatapplication.ui.theme.ChatBackgroundGradientStart

/**
 * Support Welcome Screen corresponding to Screen 1 in the design screenshot.
 *
 * @param onContactLiveChatClick Navigation action when user clicks "Contact Live Chat".
 * @param modifier Modifier for root screen layout.
 * @param onBackClick Navigation action when user clicks back button.
 */
@Composable
fun SupportScreen(
    onContactLiveChatClick: () -> Unit,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        ChatBackgroundGradientStart,
                        ChatBackgroundGradientEnd
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = androidx.compose.ui.graphics.Color.Transparent,
            topBar = {
                SupportTopBar(
                    title = "Chat with our support team",
                    onBackClick = onBackClick
                )
            },
            bottomBar = {
                BottomNavBar()
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(innerPadding)
            ) {
                SupportContentBlock(
                    onContactLiveChatClick = onContactLiveChatClick
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SupportScreenPreview() {
    AIChatApplicationTheme {
        SupportScreen(onContactLiveChatClick = {})
    }
}
