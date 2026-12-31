package com.ai.aichatapplication.data.datasource

import com.ai.aichatapplication.domain.model.ChatMessage
import com.ai.aichatapplication.domain.model.MessageRole
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.time.Duration.Companion.milliseconds

/**
 * Mock data source providing initial chat conversation data matching the design prototype
 * and simulating asynchronous AI assistant responses.
 */
class MockChatDataSource {

    private val initialMessages = listOf(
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
        ),
        ChatMessage(
            id = "3",
            senderName = "NOVA",
            text = "Can you tell me more about your problem?",
            role = MessageRole.ASSISTANT,
            timestamp = "10:35am"
        ),
        ChatMessage(
            id = "4",
            senderName = "Jessica",
            text = "I'm not really sure what's going on but somehow I can't withdraw money using my debit card.",
            role = MessageRole.USER,
            timestamp = "10:35am"
        ),
        ChatMessage(
            id = "5",
            senderName = "Jessica",
            text = "Can you help me rectify the issue?",
            role = MessageRole.USER,
            timestamp = "10:35am"
        ),
        ChatMessage(
            id = "6",
            senderName = "NOVA",
            text = "Can you tell me when last you tried to make a withdrawal and it failed?",
            role = MessageRole.ASSISTANT,
            timestamp = "10:35am"
        )
    )

    private val _messagesFlow = MutableStateFlow(initialMessages)
    val messagesFlow: Flow<List<ChatMessage>> = _messagesFlow.asStateFlow()

    /**
     * Appends a new user message and triggers a delayed assistant reply.
     *
     * @param text The text submitted by the user.
     * @return The created user [ChatMessage].
     */
    suspend fun sendMessage(text: String): ChatMessage {
        val currentTime = getCurrentFormattedTime()
        val userMsg = ChatMessage(
            senderName = "Jessica",
            text = text,
            role = MessageRole.USER,
            timestamp = currentTime
        )

        // Add user message to stream
        _messagesFlow.value += userMsg

        // Simulate network/AI response delay
        delay(1000.milliseconds)

        // Generate intelligent mock response from NOVA
        val botResponseText = generateMockAssistantResponse(text)
        val assistantMsg = ChatMessage(
            senderName = "NOVA",
            text = botResponseText,
            role = MessageRole.ASSISTANT,
            timestamp = getCurrentFormattedTime()
        )

        _messagesFlow.value += assistantMsg
        return userMsg
    }

    /**
     * Resets conversation to initial seed state.
     */
    fun resetConversation() {
        _messagesFlow.value = initialMessages
    }

    private fun getCurrentFormattedTime(): String {
        val sdf = SimpleDateFormat("h:mm a", Locale.getDefault())
        return sdf.format(Date()).lowercase(Locale.getDefault())
    }

    private fun generateMockAssistantResponse(userText: String): String {
        val lowerText = userText.lowercase(Locale.getDefault())
        return when {
            lowerText.contains("yesterday") || lowerText.contains("today") || lowerText.contains("hour") ->
                "Thank you for sharing that time frame. I am initiating a security scan on your debit card account to trace the failed transaction. Please allow me a moment."
            lowerText.contains("atm") || lowerText.contains("withdraw") || lowerText.contains("cash") ->
                "I see. Was there an error message displayed on the ATM screen, such as 'Invalid PIN' or 'Transaction Declined'?"
            lowerText.contains("card") || lowerText.contains("block") || lowerText.contains("debit") ->
                "I can help check if your debit card is temporarily locked or restricted due to security flags."
            lowerText.contains("thanks") || lowerText.contains("thank you") ->
                "You're very welcome, Jessica! I'm here 24/7 to assist you. Is there anything else I can help with?"
            else ->
                "I've noted that down. Let me cross-check with our banking operations team to ensure your debit card limits and status are updated properly."
        }
    }
}
