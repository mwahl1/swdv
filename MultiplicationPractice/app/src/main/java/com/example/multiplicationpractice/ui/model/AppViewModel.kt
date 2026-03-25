// Marshal Wahl




package com.example.multiplicationpractice.ui.model

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AppViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(AppUiState())
    val uiState: StateFlow<AppUiState> = _uiState.asStateFlow()

    var userAnswer by mutableStateOf("")
        private set

    init {
        resetGame()
    }

    fun resetGame() {
        _uiState.value = AppUiState(
            currentFirstNumber = (0..10).random(),
            currentSecondNumber = (0..10).random(),
            questionCount = 0,
            correctCount = 0
        )
        userAnswer = ""
    }

    fun updateUserAnswer(guessedAnswer: String) {
        userAnswer = guessedAnswer
    }

    fun checkUserAnswer() {
        val correctAnswer = _uiState.value.currentFirstNumber * _uiState.value.currentSecondNumber
        val isCorrect = try {
            userAnswer.toInt() == correctAnswer
        } catch (e: NumberFormatException) {
            false
        }

        _uiState.update { currentState ->
            currentState.copy(
                currentFirstNumber = (0..10).random(),
                currentSecondNumber = (0..10).random(),
                questionCount = currentState.questionCount + 1,
                correctCount = if (isCorrect) currentState.correctCount + 1 else currentState.correctCount
            )
        }
        userAnswer = ""
    }
}