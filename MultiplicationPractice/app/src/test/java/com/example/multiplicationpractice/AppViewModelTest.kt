package com.example.multiplicationpractice

import com.example.multiplicationpractice.ui.model.AppViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class AppViewModelTest {
    private val viewModel = AppViewModel()

    @Test
    fun appViewModel_CheckRandomnessAfterReset() {
        val firstNumbers = hashSetOf<Int>()
        val secondNumbers = hashSetOf<Int>()
        var hasDifferentNumbers = false

        repeat(1000) {
            viewModel.resetGame()
            val state = viewModel.uiState
            firstNumbers.add(state.value.currentFirstNumber)
            secondNumbers.add(state.value.currentSecondNumber)
            hasDifferentNumbers = hasDifferentNumbers || state.value.currentFirstNumber != state.value.currentSecondNumber
        }

        assertEquals(11, firstNumbers.size)
        assertEquals(0, firstNumbers.min())
        assertEquals(10, firstNumbers.max())
        assertEquals(11, secondNumbers.size)
        assertEquals(0, secondNumbers.min())
        assertEquals(10, secondNumbers.max())
        assert(hasDifferentNumbers)
    }

    @Test
    fun appViewModel_CheckRandomnessAfterCorrectAnswer() {
        val firstNumbers = hashSetOf<Int>()
        val secondNumbers = hashSetOf<Int>()
        var hasDifferentNumbers = false

        repeat(1000) {
            val initialState = viewModel.uiState
            val correctAnswer = initialState.value.currentFirstNumber * initialState.value.currentSecondNumber
            viewModel.updateUserAnswer("$correctAnswer")
            viewModel.checkUserAnswer()
            val updatedState = viewModel.uiState
            firstNumbers.add(updatedState.value.currentFirstNumber)
            secondNumbers.add(updatedState.value.currentSecondNumber)
            hasDifferentNumbers = hasDifferentNumbers || updatedState.value.currentFirstNumber != updatedState.value.currentSecondNumber
        }

        assertEquals(11, firstNumbers.size)
        assertEquals(0, firstNumbers.min())
        assertEquals(10, firstNumbers.max())
        assertEquals(11, secondNumbers.size)
        assertEquals(0, secondNumbers.min())
        assertEquals(10, secondNumbers.max())
        assert(hasDifferentNumbers)
    }

    @Test
    fun appViewModel_CheckRandomnessAfterIncorrectAnswer() {
        val firstNumbers = hashSetOf<Int>()
        val secondNumbers = hashSetOf<Int>()
        var hasDifferentNumbers = false

        repeat(1000) {
            val initialState = viewModel.uiState
            val incorrectAnswer = initialState.value.currentFirstNumber * initialState.value.currentSecondNumber + 1
            viewModel.updateUserAnswer("$incorrectAnswer")
            viewModel.checkUserAnswer()
            val updatedState = viewModel.uiState
            firstNumbers.add(updatedState.value.currentFirstNumber)
            secondNumbers.add(updatedState.value.currentSecondNumber)
            hasDifferentNumbers = hasDifferentNumbers || updatedState.value.currentFirstNumber != updatedState.value.currentSecondNumber
        }

        assertEquals(11, firstNumbers.size)
        assertEquals(0, firstNumbers.min())
        assertEquals(10, firstNumbers.max())
        assertEquals(11, secondNumbers.size)
        assertEquals(0, secondNumbers.min())
        assertEquals(10, secondNumbers.max())
        assert(hasDifferentNumbers)
    }

    @Test
    fun appViewModel_CheckRandomness() {
        var retryCount = 100
        while (retryCount > 0) {
            viewModel.resetGame()
            val state = viewModel.uiState
            if (state.value.currentFirstNumber != 0 && state.value.currentFirstNumber != state.value.currentSecondNumber) {
                break
            }
            --retryCount
        }

        assertNotEquals(0, retryCount)
    }

    @Test
    fun appViewModel_CheckCorrectAnswer() {
        val initialState = viewModel.uiState

        val answer = initialState.value.currentFirstNumber * initialState.value.currentSecondNumber
        val userAnswer = "$answer"
        viewModel.updateUserAnswer(userAnswer)
        viewModel.checkUserAnswer()
        val updatedState = viewModel.uiState

        assertEquals(1, updatedState.value.questionCount)
        assertEquals(1, updatedState.value.correctCount)
    }

    @Test
    fun appViewModel_CheckIncorrectAnswer() {
        val initialState = viewModel.uiState

        val answer = initialState.value.currentFirstNumber * initialState.value.currentSecondNumber + 1
        val userAnswer = "$answer"
        viewModel.updateUserAnswer(userAnswer)
        viewModel.checkUserAnswer()
        val updatedState = viewModel.uiState

        assertEquals(1, updatedState.value.questionCount)
        assertEquals(0, updatedState.value.correctCount)
    }

    @Test
    fun appViewModel_CheckGarbageAnswer() {
        val userAnswer = "abc"
        viewModel.updateUserAnswer(userAnswer)
        viewModel.checkUserAnswer()
        val updatedState = viewModel.uiState

        assertEquals(1, updatedState.value.questionCount)
        assertEquals(0, updatedState.value.correctCount)
    }

    @Test
    fun appViewMode_CheckReset() {
        viewModel.updateUserAnswer("abc")
        viewModel.checkUserAnswer()
        val initialState = viewModel.uiState
        val correctAnswer = initialState.value.currentFirstNumber * initialState.value.currentSecondNumber
        viewModel.updateUserAnswer("$correctAnswer")
        viewModel.checkUserAnswer()

        val preResetState = viewModel.uiState
        val preResetQuestionCount = preResetState.value.questionCount
        val preResetCorrectCount = preResetState.value.correctCount
        viewModel.resetGame()
        val postResetState = viewModel.uiState
        val postResetQuestionCount = postResetState.value.questionCount
        val postResetCorrectCount = postResetState.value.correctCount

        assertEquals(2, preResetQuestionCount)
        assertEquals(1, preResetCorrectCount)
        assertEquals(0, postResetQuestionCount)
        assertEquals(0, postResetCorrectCount)
    }
}