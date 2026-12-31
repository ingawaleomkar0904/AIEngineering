package com.ai.aichatapplication.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.outlined.AttachFile
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ai.aichatapplication.ui.theme.ChatPurplePrimary
import com.ai.aichatapplication.ui.theme.ChatTextPrimary
import com.ai.aichatapplication.ui.theme.ChatTextSecondary

/**
 * Message input composition bar with text field, attachment button, and send action.
 *
 * @param value Current text input string.
 * @param onValueChange Callback triggered when input text changes.
 * @param onSendClicked Callback triggered when the send button or keyboard send action is executed.
 * @param modifier Modifier for input container.
 * @param isEnabled Whether input and send actions are enabled.
 */
@Composable
fun ChatInputBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSendClicked: () -> Unit,
    modifier: Modifier = Modifier,
    isEnabled: Boolean = true
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        shape = RoundedCornerShape(28.dp),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier
                    .weight(1f),
                placeholder = {
                    Text(
                        text = "Type your message...",
                        color = ChatTextSecondary,
                        fontSize = 14.sp
                    )
                },
                singleLine = true,
                enabled = isEnabled,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                keyboardActions = KeyboardActions(onSend = {
                    if (value.isNotBlank() && isEnabled) {
                        onSendClicked()
                    }
                }),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent,
                    focusedTextColor = ChatTextPrimary,
                    unfocusedTextColor = ChatTextPrimary
                )
            )

            IconButton(
                onClick = { /* Attachment action placeholder */ },
                enabled = isEnabled,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AttachFile,
                    contentDescription = "Attach File",
                    tint = ChatTextSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }

            IconButton(
                onClick = {
                    if (value.isNotBlank() && isEnabled) {
                        onSendClicked()
                    }
                },
                enabled = isEnabled && value.isNotBlank(),
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send Message",
                    tint = if (value.isNotBlank()) ChatPurplePrimary else ChatTextSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
