package com.example

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CelebrationViewModelTest {

    @Test
    fun `initial state is not congratulated`() {
        val viewModel = CelebrationViewModel()
        val state = viewModel.uiState.value

        assertFalse(state.isCongratulated)
        assertEquals(0, state.celebrationCount)
        assertEquals(0, state.burstId)
    }

    @Test
    fun `clicking celebrate shows congratulations and increments counters`() {
        val viewModel = CelebrationViewModel()

        viewModel.onCelebrateClick()
        val firstTap = viewModel.uiState.value
        assertTrue(firstTap.isCongratulated)
        assertEquals(1, firstTap.celebrationCount)
        assertEquals(1, firstTap.burstId)
        assertEquals(0, firstTap.messageIndex)

        viewModel.onCelebrateClick()
        val secondTap = viewModel.uiState.value
        assertTrue(secondTap.isCongratulated)
        assertEquals(2, secondTap.celebrationCount)
        assertEquals(2, secondTap.burstId)
        assertEquals(1, secondTap.messageIndex)
    }

    @Test
    fun `reset returns to ready state while preserving count`() {
        val viewModel = CelebrationViewModel()
        viewModel.onCelebrateClick()
        viewModel.onResetClick()

        val state = viewModel.uiState.value
        assertFalse(state.isCongratulated)
        assertEquals(1, state.celebrationCount)
        assertEquals(0, state.burstId)
    }
}
