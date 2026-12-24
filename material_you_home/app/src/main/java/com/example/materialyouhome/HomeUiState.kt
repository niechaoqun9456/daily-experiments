package com.example.materialyouhome

enum class HomeTab(val label: String) {
    Home("Home"),
    Explore("Explore"),
    Library("Library"),
    Profile("Profile"),
}

data class HomeUiState(
    val selectedTab: HomeTab = HomeTab.Home,
    val snackbarMessage: String? = null,
) {
    fun selectTab(tab: HomeTab): HomeUiState = copy(selectedTab = tab)

    fun showFeedback(message: String): HomeUiState = copy(snackbarMessage = message)

    fun consumeSnackbar(): HomeUiState = copy(snackbarMessage = null)
}
