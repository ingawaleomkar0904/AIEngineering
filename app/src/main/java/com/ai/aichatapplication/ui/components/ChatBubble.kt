package com.ai.aichatapplication.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ai.aichatapplication.domain.model.ChatMessage
import com.ai.aichatapplication.domain.model.MessageRole
import com.ai.aichatapplication.ui.theme.ChatBubbleAssistant
import com.ai.aichatapplication.ui.theme.ChatBubbleUser
import com.ai.aichatapplication.ui.theme.ChatTextPrimary
import com.ai.aichatapplication.ui.theme.ChatTextSecondary

/**
 * Custom Compose Chat Bubble component displaying user and AI assistant messages.
 *
 * @param message The [ChatMessage] model containing message text, role, and metadata.
 * @param modifier Modifier for root item layout.
 * @param showSenderInfo Whether to display the sender name and timestamp label below the bubble.
 */
@Composable
fun ChatBubble(
    message: ChatMessage,
    modifier: Modifier = Modifier,
    showSenderInfo: Boolean = true
) {
    val isUser = message.role == MessageRole.USER
    val alignment = if (isUser) Alignment.End else Alignment.Start

    // Shapes matching the modern pill/rounded corner design from screenshot
    val bubbleShape = if (isUser) {
        RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 4.dp)
    } else {
        RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomEnd = 20.dp, bottomStart = 4.dp)
    }

    val bubbleColor = if (isUser) ChatBubbleUser else ChatBubbleAssistant
    val textColor = if (isUser) Color.White else ChatTextPrimary

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalAlignment = alignment
    ) {
        Surface(
            shape = bubbleShape,
            color = bubbleColor,
            shadowElevation = if (isUser) 1.dp else 2.dp,
            modifier = Modifier.widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                color = textColor,
                fontSize = 14.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
            )
        }

        if (showSenderInfo) {
            Text(
                text = "${message.senderName}  ${message.timestamp}",
                color = ChatTextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Normal,
                modifier = Modifier.padding(top = 4.dp, start = 4.dp, end = 4.dp)
            )
        }
    }
}