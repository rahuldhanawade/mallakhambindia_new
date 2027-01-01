package com.teammates.mallakhambindia.ui.screens.login

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.data.requestModel.LoginRequestModel
import com.teammates.mallakhambindia.repository.MainRepository
import com.teammates.mallakhambindia.utils.MyValidator
import com.teammates.mallakhambindia.utils.SharedPreferencesHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

@HiltViewModel
class LoginScreenViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val sharedPreferencesHelper: SharedPreferencesHelper,
    private val mainRepository: MainRepository
) : ViewModel() {

    val TAG = "LoginScreenViewModel"

    val myValidator = MyValidator

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _isEmailValid = MutableStateFlow(true)
    val isEmailValid: StateFlow<Boolean> = _isEmailValid.asStateFlow()

    private val _isPasswordValid = MutableStateFlow(true)
    val isPasswordValid: StateFlow<Boolean> = _isPasswordValid.asStateFlow()

    private val _isLoginEnabled = MutableStateFlow(false)
    val isLoginEnabled: StateFlow<Boolean> = _isLoginEnabled.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage = _toastMessage.asSharedFlow()

    private val _navigateToHome = MutableLiveData<Boolean>()
    val navigateToHome: LiveData<Boolean> get() = _navigateToHome

    fun resetNavigation() {
        _navigateToHome.value = false
    }

    fun onEmailChange(newEmail: String) {
        _email.value = newEmail
        _isEmailValid.value = myValidator.isValidField(newEmail)
        validateForm()
    }

    fun onPasswordChange(newPassword: String) {
        _password.value = newPassword
        _isPasswordValid.value = newPassword.isNotBlank()
        validateForm()
    }

    private fun validateForm() {
        _isLoginEnabled.value = _email.value.isNotBlank() && _password.value.isNotBlank()
    }

    fun onLogin() {
        val usernameVal = _email.value.trim()
        val passwordVal = _password.value.trim()

        if (!myValidator.isValidField(usernameVal)) {
            _isEmailValid.value = false
            viewModelScope.launch { _toastMessage.emit(context.getString(R.string.invalid_user_id)) }
            return
        }

        if (passwordVal.isEmpty()) {
            _isPasswordValid.value = false
            viewModelScope.launch { _toastMessage.emit(context.getString(R.string.invalid_password)) }
            return
        }

        login(usernameVal, passwordVal)
    }

    private fun login(username: String, passwordVal: String) {
        val loginRequestModel = LoginRequestModel(username, passwordVal)

        viewModelScope.launch {
            _isLoading.value = true
            mainRepository.getUserLogin(loginRequestModel)
                .flowOn(Dispatchers.IO)
                .catch { e ->
                    _isLoading.value = false
                    _toastMessage.emit(
                        e.message ?: context.getString(R.string.network_or_server_error)
                    )
                }
                .collect { response ->
                    if (response.success == true) {
                        val token = response.token.orEmpty()
                        val year = response.year.orEmpty()
                        val user = response.user

                        sharedPreferencesHelper.saveString("login_email", username)
                        sharedPreferencesHelper.saveString("login_password", passwordVal)
                        sharedPreferencesHelper.saveString("token", token)
                        sharedPreferencesHelper.saveString("year", year)
                        sharedPreferencesHelper.saveString("age_group", user?.ageGroup.orEmpty())
                        sharedPreferencesHelper.saveString("gender", user?.gender.orEmpty())
                        sharedPreferencesHelper.saveString(
                            "user_location",
                            user?.locationId.orEmpty()
                        )
                        sharedPreferencesHelper.saveString("comp_name", user?.compName.orEmpty())
                        sharedPreferencesHelper.saveString("comp_id", user?.compId.orEmpty())

                        getUserDetails(token)
                    } else {
                        _isLoading.value = false
                        _toastMessage.emit(context.getString(R.string.login_failed_generic))
                    }
                }
        }
    }

    private fun getUserDetails(token: String) {
        viewModelScope.launch {
            mainRepository.getUserDetails(token)
                .flowOn(Dispatchers.IO)
                .catch { e ->
                    _isLoading.value = false
                    _toastMessage.emit(
                        e.message ?: context.getString(R.string.user_details_fetch_failed)
                    )
                }
                .collect { response ->
                    _isLoading.value = false
                    val judge = response.judge
                    if (judge != null && judge.id != null) {
                        val jsonResponse = Gson().toJson(response)
                        sharedPreferencesHelper.saveBoolean("is_logged_in", true)
                        sharedPreferencesHelper.saveString("token", token)
                        sharedPreferencesHelper.saveString("userDetails", jsonResponse)

                        sharedPreferencesHelper.saveString("user_id", judge.id.toString())
                        sharedPreferencesHelper.saveString(
                            "user_judge_no",
                            judge.judgeNo?.toString().orEmpty()
                        )
                        sharedPreferencesHelper.saveString(
                            "user_judge_type",
                            judge.judgetype.orEmpty()
                        )
                        sharedPreferencesHelper.saveString("user_name", judge.name.orEmpty())
                        sharedPreferencesHelper.saveString(
                            "user_username",
                            judge.username.orEmpty()
                        )
                        sharedPreferencesHelper.saveString("user_email", judge.email.orEmpty())
                        sharedPreferencesHelper.saveString(
                            "user_mobile_no",
                            judge.mobileNo.orEmpty()
                        )

                        _toastMessage.emit(context.getString(R.string.login_successful))
                        _navigateToHome.value = true
                    } else {
                        _toastMessage.emit(context.getString(R.string.unexpected_response))
                    }
                }
        }
    }
}
