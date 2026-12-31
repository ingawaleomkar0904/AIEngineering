package com.ai.aichatapplication.domain.usecase

import com.ai.aichatapplication.domain.model.ChatMessage
import com.ai.aichatapplication.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow

/**
 * Use case to retrieve the list of chat messages as a reactive stream.
 *
 * @property repository Clean Architecture chat repository.
 */
class GetChatMessagesUseCase(
    private val repository: ChatRepository
) {
    /**
     * Executes the use case to observe chat messages.
     *
     * @return [Flow] emitting the updated list of [ChatMessage].
     */
    operator fun invoke(): Flow<List<ChatMessage>> {
        return repository.getChatMessages()
    }
}
