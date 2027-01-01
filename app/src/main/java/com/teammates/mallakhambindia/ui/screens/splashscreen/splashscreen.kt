package com.teammates.mallakhambindia.ui.screens.splashscreen

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.navigation.Destinations
import kotlinx.coroutines.delay

@Preview
@Composable
fun SplashScreen(
    navController: NavController? = null,
    viewModel: SplashScreenViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val offsetY = remember { Animatable(0f) }

    // Start logo translation animation after 4 seconds (4000ms delay, 1000ms duration)
    LaunchedEffect(Unit) {
        delay(4000)
        offsetY.animateTo(
            targetValue = -2500f,
            animationSpec = tween(durationMillis = 1000)
        )
    }

    // StartViewModel timer and listen to navigation events
    LaunchedEffect(Unit) {
        viewModel.startSplashTimer()
    }

    LaunchedEffect(Unit) {
        viewModel.navigationEvent.collect { event ->
            when (event) {
                SplashNavigationEvent.NavigateToHome -> {
                    navController?.navigate(Destinations.HomeScreen.route) {
                        popUpTo(Destinations.SplashScreen.route) { inclusive = true }
                    }
                }
                SplashNavigationEvent.NavigateToLogin -> {
                    navController?.navigate(Destinations.LoginScreen.route) {
                        popUpTo(Destinations.SplashScreen.route) { inclusive = true }
                    }
                }
                SplashNavigationEvent.ExitApp -> {
                    (context as? Activity)?.finish()
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = stringResource(R.string.logo_content_description),
            modifier = Modifier
                .size(200.dp)
                .offset(y = offsetY.value.dp)
        )
    }
}
