package com.example.materialyouhome

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class HomeUiStateTest {

    @Test
    fun initialStateMatchesFigmaHomeTab() {
        val state = HomeUiState()
        assertEquals(HomeTab.Home, state.selectedTab)
        assertNull(state.snackbarMessage)
    }

    @Test
    fun selectingExploreMovesTheActiveTab() {
        val state = HomeUiState().selectTab(HomeTab.Explore)
        assertEquals(HomeTab.Explore, state.selectedTab)
        assertNull(state.snackbarMessage)
    }

    @Test
    fun tappingExploreShowsFeedbackThenClears() {
        val shown = HomeUiState().showFeedback("Explore")
        assertEquals("Explore", shown.snackbarMessage)
        assertNull(shown.consumeSnackbar().snackbarMessage)
    }

    @Test
    fun tabSwitchKeepsExistingSnackbarUntilConsumed() {
        val state = HomeUiState()
            .showFeedback("Opened Design")
            .selectTab(HomeTab.Library)
        assertEquals(HomeTab.Library, state.selectedTab)
        assertEquals("Opened Design", state.snackbarMessage)
    }
}
