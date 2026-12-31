package com.ai.aichatapplication.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ai.aichatapplication.data.repository.ChatRepositoryImpl
import com.ai.aichatapplication.domain.repository.ChatRepository
import com.ai.aichatapplication.domain.usecase.GetChatMessagesUseCase
import com.ai.aichatapplication.domain.usecase.SendMessageUseCase
import com.ai.aichatapplication.presentation.model.ChatUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ViewModel managing the state and user actions for the Chat Screen.
 *
 * @property repository Clean Architecture repository supplying chat data.
 */
class ChatViewModel(
    private val repository: ChatRepository = ChatRepositoryImpl(),
) : ViewModel() {

    private val getChatMessagesUseCase = GetChatMessagesUseCase(repository)
    private val sendMessageUseCase = SendMessageUseCase(repository)

    private val _uiState = MutableStateFlow(ChatUiState())
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    init {
        observeMessages()
    }

    /**
     * Subscribes to the continuous stream of chat messages from domain layer.
     */
    private fun observeMessages() {
        viewModelScope.launch {
            getChatMessagesUseCase().collect { messageList ->
                _uiState.update { currentState ->
                    currentState.copy(messages = messageList)
                }
            }
        }
    }

    /**
     * Updates the current message text in the UI state.
     *
     * @param text New text entered by the user.
     */
    fun onInputTextChanged(text: String) {
        _uiState.update { it.copy(inputText = text) }
    }

    /**
     * Dispatches the current user message to the domain layer and clears input field.
     */
    fun onSendMessage() {
        val currentInput = _uiState.value.inputText
        if (currentInput.isBlank() || _uiState.value.isGeneratingResponse) return

        _uiState.update { it.copy(inputText = "", isGeneratingResponse = true) }

        viewModelScope.launch {
            val result = sendMessageUseCase(currentInput)
            result.onFailure { error ->
                _uiState.update { state ->
                    state.copy(
                        isGeneratingResponse = false,
                        errorMessage = error.localizedMessage ?: "Failed to send message"
                    )
                }
            }.onSuccess { _ ->
                _uiState.update { state -> state.copy(isGeneratingResponse = false) }
            }
        }
    }

    /**
     * Clears error message from UI state.
     */
    fun onClearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    /**
     * Resets conversation to initial seed state.
     */
    fun onResetConversation() {
        viewModelScope.launch {
            repository.resetConversation()
        }
    }
}
