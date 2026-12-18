package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.StudioScreen
import com.example.ui.screens.DressUpScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LookbookScreen
import com.example.ui.screens.MakeupScreen
import com.example.ui.screens.PhotoShootScreen
import com.example.ui.theme.BerryInk
import com.example.ui.theme.OutlineSoft
import com.example.ui.theme.PetalPopTheme
import com.example.ui.theme.StrawberryRose
import com.example.ui.viewmodel.StudioViewModel
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PetalPopTheme {
                PetalPopApp()
            }
        }
    }
}

@Composable
fun PetalPopApp(viewModel: StudioViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    BackHandler(enabled = state.currentScreen != StudioScreen.HOME || state.photoScoreResult != null) {
        viewModel.navigateBack()
    }

    LaunchedEffect(state.toastTrigger) {
        if (state.toastMessage != null) {
            delay(2000)
            viewModel.clearToast()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        AnimatedContent(
            targetState = state.currentScreen,
            transitionSpec = {
                fadeIn(tween(240)) togetherWith fadeOut(tween(180))
            },
            label = "screen_transition",
        ) { screen ->
            when (screen) {
                StudioScreen.HOME -> HomeScreen(
                    state = state,
                    onNavigate = { viewModel.navigateTo(it) },
                    onOpenLook = {
                        viewModel.loadLookbookEntry(it)
                        viewModel.navigateTo(StudioScreen.DRESS_UP)
                    },
                )
                StudioScreen.MAKEUP -> MakeupScreen(
                    state = state,
                    viewModel = viewModel,
                    onBack = { viewModel.navigateBack() },
                    onGoDressUp = { viewModel.navigateTo(StudioScreen.DRESS_UP) },
                )
                StudioScreen.DRESS_UP -> DressUpScreen(
                    state = state,
                    viewModel = viewModel,
                    onBack = { viewModel.navigateBack() },
                    onGoPhotoShoot = { viewModel.navigateTo(StudioScreen.PHOTO_SHOOT) },
                )
                StudioScreen.PHOTO_SHOOT -> PhotoShootScreen(
                    state = state,
                    viewModel = viewModel,
                    onBack = { viewModel.navigateBack() },
                    onOpenLookbook = { viewModel.navigateTo(StudioScreen.LOOKBOOK) },
                )
                StudioScreen.LOOKBOOK -> LookbookScreen(
                    state = state,
                    onBack = { viewModel.navigateBack() },
                    onWearEntry = {
                        viewModel.loadLookbookEntry(it)
                        viewModel.navigateTo(StudioScreen.DRESS_UP)
                    },
                    onDeleteEntry = { viewModel.deleteLookbookEntry(it) },
                    onStartShoot = { viewModel.navigateTo(StudioScreen.PHOTO_SHOOT) },
                )
            }
        }

        // Cute floating reward / feedback pill
        AnimatedVisibility(
            visible = state.toastMessage != null,
            enter = fadeIn() + slideInVertically { -it },
            exit = fadeOut() + slideOutVertically { -it },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .statusBarsPadding()
                .padding(top = 64.dp),
        ) {
            state.toastMessage?.let { message ->
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, OutlineSoft),
                    shadowElevation = 8.dp,
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 9.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = StrawberryRose,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = message,
                            style = MaterialTheme.typography.labelLarge,
                            color = BerryInk,
                        )
                    }
                }
            }
        }
    }
}
