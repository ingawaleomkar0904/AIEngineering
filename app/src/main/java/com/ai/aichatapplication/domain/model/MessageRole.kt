package com.ai.aichatapplication.domain.model

/**
 * Represents the role of a participant in a chat conversation.
 */
enum class MessageRole {
    /**
     * Message sent by the end user.
     */
    USER,

    /**
     * Message sent by the AI assistant or support bot (e.g., NOVA).
     */
    ASSISTANT,

    /**
     * System status or informational message.
     */
    SYSTEM
}
