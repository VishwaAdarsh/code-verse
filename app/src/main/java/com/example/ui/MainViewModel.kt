package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.CodeVerseRepository
import com.example.data.CourseEntity
import com.example.remote.askAITutor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ChatMessage(val role: String, val text: String)

class MainViewModel(private val repository: CodeVerseRepository) : ViewModel() {
    
    val user = repository.user.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
    val enrolledCourses = repository.enrolledCourses.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    val allCourses = repository.allCourses.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _chatHistory = MutableStateFlow<List<ChatMessage>>(
        listOf(ChatMessage("ai", "Hello! I'm your CodeVerse AI Tutor. What would you like to learn today?"))
    )
    val chatHistory: StateFlow<List<ChatMessage>> = _chatHistory

    private val _isAiThinking = MutableStateFlow(false)
    val isAiThinking: StateFlow<Boolean> = _isAiThinking

    init {
        viewModelScope.launch {
            repository.initializeDefaultData()
        }
    }

    fun sendMessageToAI(message: String) {
        if (message.isBlank()) return
        
        _chatHistory.update { current ->
            current + ChatMessage("user", message)
        }
        _isAiThinking.value = true
        
        viewModelScope.launch {
            val reply = askAITutor(message)
            _chatHistory.update { current ->
                current + ChatMessage("ai", reply)
            }
            _isAiThinking.value = false
        }
    }
}
