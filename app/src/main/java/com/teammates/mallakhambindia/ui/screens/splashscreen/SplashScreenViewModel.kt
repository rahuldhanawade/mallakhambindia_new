package com.teammates.mallakhambindia.ui.screens.splashscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teammates.mallakhambindia.utils.SharedPreferencesHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

sealed class SplashNavigationEvent {
    object NavigateToHome : SplashNavigationEvent()
    object NavigateToLogin : SplashNavigationEvent()
    object ExitApp : SplashNavigationEvent()
}

@HiltViewModel
class SplashScreenViewModel @Inject constructor(
    private val sharedPreferencesHelper: SharedPreferencesHelper
) : ViewModel() {

    private val _navigationEvent = MutableSharedFlow<SplashNavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    fun startSplashTimer() {
        viewModelScope.launch {
            // Total duration: 5 seconds (matching 5000ms in Handler postDelayed)
            delay(5000)

            val isAppActive = sharedPreferencesHelper.getString("is_app_active")
            val userId = sharedPreferencesHelper.getString("user_id")
            val isLoggedIn = sharedPreferencesHelper.getBoolean("is_logged_in")
            val token = sharedPreferencesHelper.getString("token")

            val isUserLoggedIn = isLoggedIn ||
                (userId.isNotBlank() && !userId.equals("undefined", ignoreCase = true)) ||
                token.isNotBlank()

            if ("true".equals(isAppActive, ignoreCase = true)) {
                _navigationEvent.emit(SplashNavigationEvent.ExitApp)
            } else if (isUserLoggedIn) {
                _navigationEvent.emit(SplashNavigationEvent.NavigateToHome)
            } else {
                _navigationEvent.emit(SplashNavigationEvent.NavigateToLogin)
            }
        }
    }
}
