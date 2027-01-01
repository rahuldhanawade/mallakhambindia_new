package com.teammates.mallakhambindia.ui.screens.teams

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.data.responseModel.TeamData
import com.teammates.mallakhambindia.ui.screens.login.DefaultFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamListScreen(
    onBack: () -> Unit,
    onTeamSelected: (TeamData) -> Unit,
    viewModel: TeamListViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var search by remember { mutableStateOf("") }
    val visibleTeams = remember(state.teams, search) {
        if (search.isBlank()) {
            state.teams
        } else {
            state.teams.filter {
                it.teamName.contains(search, ignoreCase = true) ||
                    it.ageGroup.contains(search, ignoreCase = true) ||
                    it.coachName.contains(search, ignoreCase = true)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.team_list_title),
                        fontFamily = DefaultFont,
                        color = Color.White
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            stringResource(R.string.back_content_description),
                            tint = Color.White
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { if (search.isNotEmpty()) search = "" }) {
                        Icon(
                            Icons.Default.Search,
                            stringResource(R.string.team_search_hint),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        containerColor = Color.Black
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding)
                .padding(top = 20.dp)
                .background(Color.White, RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                .padding(10.dp)
        ) {
            TextField(
                value = search,
                onValueChange = { search = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(
                        stringResource(R.string.team_search_hint),
                        fontFamily = DefaultFont
                    )
                },
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color(0xFFFF6600),
                    unfocusedIndicatorColor = Color.LightGray,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )
            Spacer(Modifier.height(6.dp))
            when {
                state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFFFF6600))
                }
                state.error != null -> EmptyOrError(state.error!!, onRetry = viewModel::refresh)
                visibleTeams.isEmpty() -> EmptyOrError(
                    stringResource(R.string.no_data_found),
                    onRetry = null
                )
                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    items(visibleTeams, key = { it.id }) { team ->
                        TeamCard(team = team, onClick = { onTeamSelected(team) })
                    }
                }
            }
        }
    }
}

@Composable
private fun TeamCard(team: TeamData, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(5.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Column(
                Modifier.weight(1f).padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                TeamField(stringResource(R.string.team_age_group_label), team.ageGroup)
                TeamField(stringResource(R.string.team_name_label), team.teamName)
                TeamField(stringResource(R.string.contact_number_label), team.mobile)
                TeamField(stringResource(R.string.gender_label), team.gender)
            }
            Column(
                modifier = Modifier.background(Color(0xFFFF6600)).padding(
                    horizontal = 18.dp,
                    vertical = 22.dp
                ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    stringResource(R.string.view_team),
                    fontSize = 16.sp,
                    color = Color.White,
                    fontFamily = DefaultFont
                )
            }
        }
    }
}

@Composable
private fun TeamField(label: String, value: String) {
    Row {
        Text(label, fontFamily = DefaultFont, fontSize = 14.sp, color = Color.Black)
        Text(value, fontFamily = DefaultFont, fontSize = 14.sp, color = Color(0xFFFF6600))
    }
}

@Composable
private fun EmptyOrError(message: String, onRetry: (() -> Unit)?) {
    Column(
        Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(message, fontFamily = DefaultFont, fontSize = 20.sp, color = Color.Black)
        if (onRetry != null) {
            Text(
                stringResource(R.string.tap_to_retry),
                modifier = Modifier.clickable(onClick = onRetry).padding(12.dp),
                color = Color(0xFFFF6600)
            )
        }
    }
}
