package com.example.amplitudesessionreplayuiissues

import androidx.compose.ui.graphics.Color
import kotlinx.serialization.Serializable

val tabs = listOf(NavigationScreen.MainTab1, NavigationScreen.MainTab2, NavigationScreen.MainTab3)

@Serializable
sealed class NavigationScreen {

    abstract val title: String
    abstract val color: Color

    @Serializable
    data object MainTab1 : NavigationScreen() {
        override val title = "Tab 1"
        override val color = Color.Red
    }

    @Serializable
    data object MainTab2 : NavigationScreen() {
        override val title = "Tab 2"
        override val color = Color.Green
    }

    @Serializable
    data object MainTab3 : NavigationScreen() {
        override val title = "Tab 3"
        override val color = Color.Blue
    }

}