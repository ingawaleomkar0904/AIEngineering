package com.ai.aichatapplication.domain.repository

import com.ai.aichatapplication.domain.model.ChatMessage
import kotlinx.coroutines.flow.Flow

/**
 * Clean Architecture repository interface defining chat data operations.
 */
interface ChatRepository {

    /**
     * Retrieves the continuous stream of chat messages.
     *
     * @return A [Flow] emitting the list of current [ChatMessage]s.
     */
    fun getChatMessages(): Flow<List<ChatMessage>>

    /**
     * Sends a user message and triggers the AI response process.
     *
     * @param userMessage Text content of the user's message.
     * @return The created user [ChatMessage].
     */
    suspend fun sendMessage(userMessage: String): ChatMessage

    /**
     * Resets or clears the current conversation to initial state.
     */
    suspend fun resetConversation()
}
