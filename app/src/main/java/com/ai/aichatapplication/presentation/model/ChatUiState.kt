package com.ai.aichatapplication.presentation.model

import com.ai.aichatapplication.domain.model.ChatMessage

/**
 * UI State model representing the current state of the Chat screen.
 *
 * @property messages The list of [ChatMessage]s to display in the chat stream.
 * @property inputText Current value of the text input field.
 * @property isGeneratingResponse Indicates if the AI assistant is typing/processing a reply.
 * @property errorMessage Optional error message text for displaying toast or banner error.
 * @property assistantName Name of the support assistant (e.g. "NOVA").
 * @property assistantStatus Status text of the assistant (e.g. "Online").
 */
data class ChatUiState(
    val messages: List<ChatMessage> = emptyList(),
    val inputText: String = "",
    val isGeneratingResponse: Boolean = false,
    val errorMessage: String? = null,
    val assistantName: String = "NOVA",
    val assistantStatus: String = "Online"
)
