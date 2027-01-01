package com.teammates.mallakhambindia.ui.screens.teams

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.data.responseModel.TeamPlayerData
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

data class TeamDetailsUiState(
    val players: List<TeamPlayerData> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class TeamDetailsViewModel @Inject constructor(
    @ApplicationContext private val context: Context,
    private val preferences: SharedPreferencesHelper,
    private val repository: MainRepository
) : ViewModel() {
    private var loadJob: Job? = null
    private val _state = MutableStateFlow(TeamDetailsUiState())
    val state: StateFlow<TeamDetailsUiState> = _state.asStateFlow()

    fun load(teamId: String) {
        loadJob?.cancel()
        _state.value = _state.value.copy(isLoading = true, error = null)
        loadJob = viewModelScope.launch {
            repository.getTeamPlayers(
                token = preferences.getString("token"),
                judgeId = preferences.getString("user_id"),
                teamId = teamId,
                competitionYear = preferences.getString("year"),
                location = preferences.getString("user_location")
            ).flowOn(Dispatchers.IO)
                .catch { error ->
                    _state.value = TeamDetailsUiState(
                        error = error.message ?: context.getString(R.string.players_load_failed)
                    )
                }
                .collect { response ->
                    _state.value = TeamDetailsUiState(
                        players = if (response.success == true) response.data else emptyList(),
                        isLoading = false,
                        error = if (response.success == true) null else response.message
                    )
                }
        }
    }
}
