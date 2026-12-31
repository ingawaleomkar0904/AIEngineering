package com.ai.aichatapplication.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ai.aichatapplication.domain.model.ChatMessage
import com.ai.aichatapplication.domain.model.MessageRole
import com.ai.aichatapplication.presentation.model.ChatUiState
import com.ai.aichatapplication.ui.components.ChatBubble
import com.ai.aichatapplication.ui.components.ChatInputBar
import com.ai.aichatapplication.ui.components.ChatTopBar
import com.ai.aichatapplication.ui.theme.AIChatApplicationTheme
import com.ai.aichatapplication.ui.theme.ChatBackgroundGradientEnd
import com.ai.aichatapplication.ui.theme.ChatBackgroundGradientStart
import com.ai.aichatapplication.ui.theme.ChatPurplePrimary
import com.ai.aichatapplication.ui.theme.ChatTextSecondary

/**
 * Modern AI Chat screen composable matching Screen 2 in design screenshot ("Chat with NOVA").
 *
 * @param uiState Current UI state containing messages and status.
 * @param onInputTextChanged Callback when user updates the text input.
 * @param onSendMessage Callback when user submits a chat message.
 * @param onBackClick Navigation callback when back button is tapped.
 * @param modifier Modifier for root container.
 * @param onOptionsClick Callback when top bar action menu is tapped.
 * @param onErrorDismissed Callback when error notification is dismissed.
 */
@Composable
fun ChatScreen(
    uiState: ChatUiState,
    onInputTextChanged: (String) -> Unit,
    onSendMessage: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    onOptionsClick: () -> Unit = {},
    onErrorDismissed: () -> Unit = {},
) {
    val listState = rememberLazyListState()
    val snackbarHostState = remember { SnackbarHostState() }

    // Scroll to latest message on update
    LaunchedEffect(uiState.messages.size, uiState.isGeneratingResponse) {
        if (uiState.messages.isNotEmpty()) {
            val targetIndex = (uiState.messages.size - 1) + if (uiState.isGeneratingResponse) 1 else 0
            listState.animateScrollToItem(index = targetIndex)
        }
    }

    // Handle error notifications
    uiState.errorMessage?.let { errorText ->
        LaunchedEffect(errorText) {
            snackbarHostState.showSnackbar(errorText)
            onErrorDismissed()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        ChatBackgroundGradientStart,
                        ChatBackgroundGradientEnd,
                    )
                )
            )
    ) {
        Scaffold(
            containerColor = Color.Transparent,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                ChatTopBar(
                    title = "Chat with ${uiState.assistantName}",
                    subtitle = uiState.assistantStatus,
                    onBackClick = onBackClick,
                    onOptionsClick = onOptionsClick
                )
            },
            bottomBar = {
                ChatInputBar(
                    value = uiState.inputText,
                    onValueChange = onInputTextChanged,
                    onSendClicked = onSendMessage,
                    isEnabled = !uiState.isGeneratingResponse,
                    modifier = Modifier.imePadding()
                )
            }
        ) { innerPadding ->
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp),
                contentPadding = PaddingValues(top = 12.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                itemsIndexed(
                    items = uiState.messages,
                    key = { _, msg -> msg.id }
                ) { index, message ->
                    // Determine if next message belongs to same sender to group timestamps
                    val isNextFromSameSender = (index + 1 < uiState.messages.size) &&
                            (uiState.messages[index + 1].senderName == message.senderName)

                    ChatBubble(
                        message = message,
                        showSenderInfo = !isNextFromSameSender
                    )
                }

                // AI assistant typing indicator item
                item {
                    AnimatedVisibility(
                        visible = uiState.isGeneratingResponse,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp, horizontal = 4.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .size(16.dp)
                                    .padding(end = 6.dp),
                                color = ChatPurplePrimary,
                                strokeWidth = 2.dp
                            )
                            Text(
                                text = "${uiState.assistantName} is typing...",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Normal,
                                color = ChatTextSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ChatScreenPreview() {
    val sampleMessages = listOf(
        ChatMessage(
            id = "1",
            senderName = "NOVA",
            text = "Hi Jessica, I'm NOVA, Your customer support bot. How may I help you today?",
            role = MessageRole.ASSISTANT,
            timestamp = "10:35am"
        ),
        ChatMessage(
            id = "2",
            senderName = "Jessica",
            text = "Hello, NOVA. I have an issue with my debit card. Can you help out?",
            role = MessageRole.USER,
            timestamp = "10:35am"
        )
    )

    AIChatApplicationTheme {
        ChatScreen(
            uiState = ChatUiState(messages = sampleMessages),
            onInputTextChanged = {},
            onSendMessage = {},
            onBackClick = {}
        )
    }
}
