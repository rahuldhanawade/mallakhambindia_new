package com.teammates.mallakhambindia.ui.screens.homescreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import com.teammates.mallakhambindia.data.requestModel.CompetitionTypeRequestModel
import com.teammates.mallakhambindia.data.requestModel.LoginRequestModel
import com.teammates.mallakhambindia.data.responseModel.UserDetailsResponse
import com.teammates.mallakhambindia.repository.MainRepository
import com.teammates.mallakhambindia.utils.SharedPreferencesHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch

data class HomeUiState(
    val compName: String = "",
    val judgeName: String = "",
    val judgeType: String = "",
    val gender: String = "",
    val ageGroup: String = "",
    val location: String = "",
    val marksA: String = "0.0",
    val maxA: String = "0",
    val marksB: String = "0.0",
    val maxB: String = "0",
    val marksC: String = "0.0",
    val maxC: String = "0",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

@HiltViewModel
class HomeScreenViewModel @Inject constructor(
    private val sharedPreferencesHelper: SharedPreferencesHelper,
    private val mainRepository: MainRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    val gson = Gson()

    val judgeData: UserDetailsResponse?
        get() {
            val json = sharedPreferencesHelper.getString("userDetails")
            return if (json.isNotBlank()) {
                try {
                    gson.fromJson(json, UserDetailsResponse::class.java)
                } catch (_: Exception) {
                    null
                }
            } else {
                null
            }
        }

    init {
        loadInitialData()
        reloginAndFetchCompetitionType()
    }

    fun loadInitialData() {
        val compName = sharedPreferencesHelper.getString("comp_name")
        val year = sharedPreferencesHelper.getString("year")
        val fullCompName = if (year.isNotBlank()) "$compName $year" else compName

        _uiState.value = _uiState.value.copy(
            compName = fullCompName,
            judgeName = sharedPreferencesHelper.getString("user_name"),
            judgeType = sharedPreferencesHelper.getString("user_judge_type"),
            gender = sharedPreferencesHelper.getString("gender"),
            ageGroup = sharedPreferencesHelper.getString("age_group"),
            location = sharedPreferencesHelper.getString("user_location")
        )
    }

    fun reloginAndFetchCompetitionType() {
        val email = sharedPreferencesHelper.getString("login_email")
        val password = sharedPreferencesHelper.getString("login_password")
        val location = sharedPreferencesHelper.getString("user_location")

        if (email.isBlank() || password.isBlank()) {
            fetchCompetitionType()
            return
        }

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            mainRepository.getUserLogin(LoginRequestModel(email, password, location))
                .flowOn(Dispatchers.IO)
                .catch {
                    fetchCompetitionType()
                }
                .collect { response ->
                    if (response.success == true && !response.token.isNullOrBlank()) {
                        sharedPreferencesHelper.saveString("token", response.token.orEmpty())
                    }
                    fetchCompetitionType()
                }
        }
    }

    fun fetchCompetitionType() {
        val compId = sharedPreferencesHelper.getString("comp_id")
        val userLocation = sharedPreferencesHelper.getString("user_location")
        val year = sharedPreferencesHelper.getString("year")
        val token = sharedPreferencesHelper.getString("token")

        if (compId.isBlank() || userLocation.isBlank()) {
            _uiState.value = _uiState.value.copy(isLoading = false)
            return
        }

        val request = CompetitionTypeRequestModel(
            competitionId = compId,
            locationId = userLocation,
            competitionYear = year
        )

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            mainRepository.getCurrentCompetitionType(token, request)
                .flowOn(Dispatchers.IO)
                .catch { e ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = e.message
                    )
                }
                .collect { response ->
                    _uiState.value = _uiState.value.copy(isLoading = false)
                    if (response.success == true && response.elements != null) {
                        val elementsJson = gson.toJson(response.elements)
                        sharedPreferencesHelper.saveString("element", elementsJson)

                        var marksA = "0.0"; var maxA = "0"
                        var marksB = "0.0"; var maxB = "0"
                        var marksC = "0.0"; var maxC = "0"

                        response.elements.forEach { elem ->
                            when (elem.elementName?.trim()?.uppercase()) {
                                "A" -> {
                                    marksA = elem.marks ?: "0.0"
                                    maxA = elem.max ?: "0"
                                }
                                "B" -> {
                                    marksB = elem.marks ?: "0.0"
                                    maxB = elem.max ?: "0"
                                }
                                "C" -> {
                                    marksC = elem.marks ?: "0.0"
                                    maxC = elem.max ?: "0"
                                }
                            }
                        }

                        _uiState.value = _uiState.value.copy(
                            marksA = marksA,
                            maxA = maxA,
                            marksB = marksB,
                            maxB = maxB,
                            marksC = marksC,
                            maxC = maxC
                        )
                    } else if (!response.message.isNullOrBlank()) {
                        _uiState.value = _uiState.value.copy(errorMessage = response.message)
                    }
                }
        }
    }

    fun logout() {
        sharedPreferencesHelper.clear()
    }
}
