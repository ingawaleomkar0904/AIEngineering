package com.ai.aichatapplication.domain.model

import java.util.UUID

/**
 * Domain data model representing an individual chat message.
 *
 * @property id Unique identifier for the message.
 * @property senderName Display name of the message sender (e.g., "Jessica", "NOVA").
 * @property text Text content of the chat message.
 * @property role The [MessageRole] indicating whether the message is from the user or assistant.
 * @property timestamp Human-readable timestamp string (e.g., "10:35am").
 * @property timestampEpoch Milliseconds since epoch representing message creation time.
 */
data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val senderName: String,
    val text: String,
    val role: MessageRole,
    val timestamp: String,
    val timestampEpoch: Long = System.currentTimeMillis()
)
