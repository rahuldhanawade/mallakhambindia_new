package com.teammates.mallakhambindia.ui.screens.teams

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.data.responseModel.TeamPlayerData
import com.teammates.mallakhambindia.ui.screens.login.DefaultFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamDetailsScreen(
    teamId: String,
    teamName: String,
    gender: String,
    ageGroup: String,
    onBack: () -> Unit,
    viewModel: TeamDetailsViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    LaunchedEffect(teamId) { viewModel.load(teamId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(teamName, fontFamily = DefaultFont, color = Color.White) },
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
                    IconButton(onClick = { viewModel.load(teamId) }) {
                        Icon(
                            Icons.Default.Refresh,
                            stringResource(R.string.refresh_players_content_description),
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
            modifier = Modifier.fillMaxSize().padding(padding).padding(top = 10.dp)
                .background(Color.White, RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                .padding(10.dp)
        ) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                SummaryCard(
                    state.players.size.toString(),
                    stringResource(R.string.total_player_label),
                    Modifier.weight(1f)
                )
                SummaryCard(gender, stringResource(R.string.gender_label), Modifier.weight(1f))
                SummaryCard(ageGroup, stringResource(R.string.age_group_label), Modifier.weight(1f))
            }
            Spacer(Modifier.height(10.dp))
            when {
                state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFFFF6600))
                }
                state.error != null && state.players.isEmpty() -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        state.error ?: stringResource(R.string.no_data_found),
                        fontFamily = DefaultFont,
                        fontSize = 20.sp
                    )
                }
                state.players.isEmpty() -> Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        stringResource(R.string.no_data_found),
                        fontFamily = DefaultFont,
                        fontSize = 20.sp
                    )
                }
                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                    items(state.players, key = { it.playerId }) { player -> PlayerCard(player) }
                }
            }
        }
    }
}

@Composable
private fun SummaryCard(value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            Modifier.fillMaxWidth().padding(vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(value, fontFamily = DefaultFont, fontSize = 17.sp, color = Color.Black)
            Text(label, fontFamily = DefaultFont, fontSize = 14.sp, color = Color(0xFFFF6600))
        }
    }
}

@Composable
private fun PlayerCard(player: TeamPlayerData) {
    Column(
        Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 5.dp),
        horizontalAlignment = Alignment.End
    ) {
        Box(
            Modifier.background(Color(0xFFFF6600), RoundedCornerShape(8.dp)).padding(
                horizontal = 12.dp,
                vertical = 2.dp
            )
        ) {
            Text(
                stringResource(R.string.player_age_format, player.age),
                fontFamily = DefaultFont,
                color = Color.White,
                fontSize = 14.sp
            )
        }
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(10.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                ScoreLine(stringResource(R.string.player_name_label), player.participantName)
                ScoreLine(
                    stringResource(R.string.senior_judge_score_label),
                    player.seniorJudgeScore
                )
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    ScoreLine(stringResource(R.string.judge_one_score_label), player.judgeOneScore)
                    ScoreLine(stringResource(R.string.judge_two_score_label), player.judgeTwoScore)
                }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    ScoreLine(
                        stringResource(R.string.judge_three_score_label),
                        player.judgeThreeScore
                    )
                    ScoreLine(
                        stringResource(R.string.judge_four_score_label),
                        player.judgeFourScore
                    )
                }
            }
        }
    }
}

@Composable
private fun ScoreLine(label: String, value: String) {
    Row {
        Text(label, fontFamily = DefaultFont, fontSize = 14.sp, color = Color.Black)
        Text(
            value.ifBlank { stringResource(R.string.empty_value) },
            fontFamily = DefaultFont,
            fontSize = 14.sp,
            color = Color(0xFFFF6600)
        )
    }
}
