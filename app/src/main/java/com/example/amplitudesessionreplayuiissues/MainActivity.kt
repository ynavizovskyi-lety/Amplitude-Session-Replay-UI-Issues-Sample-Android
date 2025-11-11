package com.example.amplitudesessionreplayuiissues

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.chrisbanes.haze.HazeProgressive
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainContent()
        }
    }

}

@Composable
private fun MainContent() {
    val navController = rememberNavController()
    val hazeState = rememberHazeState()

    Scaffold(
        bottomBar = {
            BottomBar(
                hazeState = hazeState,
                onCLick = { navController.navigate(it) },
            )
        }
    ) { contentPaddings ->
        NavHost(
            modifier = Modifier
                .fillMaxSize()
                .hazeSource(hazeState),
            navController = navController,
            startDestination = NavigationScreen.MainTab1,
            builder = {
                composable<NavigationScreen.MainTab1> { MainTab(NavigationScreen.MainTab1) }
                composable<NavigationScreen.MainTab2> { MainTab(NavigationScreen.MainTab2) }
                composable<NavigationScreen.MainTab3> { MainTab(NavigationScreen.MainTab3) }
            },
        )
    }
}

@Composable
private fun BottomBar(
    hazeState: HazeState,
    onCLick: (NavigationScreen) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .hazeEffect(
                state = hazeState,
            ) {
                progressive = HazeProgressive.verticalGradient(
                    startIntensity = 0f,
                    endIntensity = 0.3f,
                )
            }
            .padding(bottom = 64.dp),
        horizontalArrangement = Arrangement.Center
    ) {
        tabs.forEach { tab ->
            Box(
                modifier = Modifier
                    .background(Color.Gray)
                    .clickable { onCLick(tab) }
                    .padding(horizontal = 16.dp, vertical = 8.dp),
            ) {
                Text(text = tab.title)
            }
        }
    }
}

@Composable
private fun MainTab(data: NavigationScreen) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color.White),
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(data.color)
                .background(Color.White.copy(alpha = 0.75f))
        ) {
            items(50) {
                val hazeState = rememberHazeState()
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .hazeSource(hazeState)
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.25f),
                                )
                            )
                        ),
                ) {
                    Text(
                        modifier = Modifier
                            .padding(16.dp)
                            .hazeEffect(state = hazeState) {
                                progressive = HazeProgressive.verticalGradient(
                                    startIntensity = 0.0f,
                                    endIntensity = 0.8f
                                )
                            },
                        text = data.javaClass.name.split("$")[1] + " " + it.toString(),
                    )
                }
            }
        }
    }
}