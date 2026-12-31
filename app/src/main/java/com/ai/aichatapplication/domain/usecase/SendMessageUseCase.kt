package com.ai.aichatapplication.domain.usecase

import com.ai.aichatapplication.domain.model.ChatMessage
import com.ai.aichatapplication.domain.repository.ChatRepository

/**
 * Use case responsible for sending a user message and receiving an AI assistant response.
 *
 * @property repository Clean Architecture chat repository.
 */
class SendMessageUseCase(
    private val repository: ChatRepository
) {
    /**
     * Executes the message dispatch logic.
     *
     * @param messageText Content of the user's message.
     * @return Result containing the sent [ChatMessage] or throws error if empty.
     */
    suspend operator fun invoke(messageText: String): Result<ChatMessage> {
        val trimmed = messageText.trim()
        if (trimmed.isEmpty()) {
            return Result.failure(IllegalArgumentException("Message cannot be empty"))
        }
        return try {
            val message = repository.sendMessage(trimmed)
            Result.success(message)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
