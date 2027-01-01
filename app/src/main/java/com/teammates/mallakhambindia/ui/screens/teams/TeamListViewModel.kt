package com.teammates.mallakhambindia.ui.screens.teams

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.data.responseModel.TeamData
import com.teammates.mallakhambindia.repository.MainRepository
import com.teammates.mallakhambindia.utils.SharedPreferencesHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import kotlinx.coroutines.Job

data class TeamListUiState(
    val teams: List<TeamData> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class TeamListViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val preferences: SharedPreferencesHelper,
    private val repository: MainRepository
) : ViewModel() {
    private var loadJob: Job? = null
    private val _state = MutableStateFlow(TeamListUiState())
    val state: StateFlow<TeamListUiState> = _state.asStateFlow()

    init { refresh() }

    fun refresh() {
        loadJob?.cancel()
        _state.value = _state.value.copy(isLoading = true, error = null)
        loadJob = viewModelScope.launch {
            repository.getTeams(
                token = preferences.getString("token"),
                gender = preferences.getString("gender"),
                competitionId = preferences.getString("comp_id"),
                ageGroup = preferences.getString("age_group"),
                competitionYear = preferences.getString("year"),
                locationId = preferences.getString("user_location")
            ).flowOn(Dispatchers.IO)
                .catch { error ->
                    _state.value = TeamListUiState(
                        error = error.message ?: context.getString(R.string.team_list_load_failed)
                    )
                }
                .collect { response ->
                    _state.value = TeamListUiState(
                        teams = if (response.success == true) response.data else emptyList(),
                        error = if (response.success == true) null else response.message,
                        isLoading = false
                    )
                }
        }
    }
}
