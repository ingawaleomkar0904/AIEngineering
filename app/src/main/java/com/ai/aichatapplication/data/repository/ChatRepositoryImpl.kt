package com.ai.aichatapplication.data.repository

import com.ai.aichatapplication.data.datasource.MockChatDataSource
import com.ai.aichatapplication.domain.model.ChatMessage
import com.ai.aichatapplication.domain.repository.ChatRepository
import kotlinx.coroutines.flow.Flow

/**
 * Concrete implementation of [ChatRepository] that interacts with [MockChatDataSource].
 *
 * @property dataSource Data source providing chat persistence and mock AI streaming.
 */
class ChatRepositoryImpl(
    private val dataSource: MockChatDataSource = MockChatDataSource()
) : ChatRepository {

    override fun getChatMessages(): Flow<List<ChatMessage>> {
        return dataSource.messagesFlow
    }

    override suspend fun sendMessage(userMessage: String): ChatMessage {
        return dataSource.sendMessage(userMessage)
    }

    override suspend fun resetConversation() {
        dataSource.resetConversation()
    }
}
