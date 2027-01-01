package com.teammates.mallakhambindia.ui.screens.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.navigation.Destinations
import com.teammates.mallakhambindia.ui.components.LoadingDialog
import com.teammates.mallakhambindia.ui.screens.login.DefaultFont

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavHostController,
    onOpenDrawer: () -> Unit = {},
    viewModel: HomeScreenViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.welcome_title), fontFamily = DefaultFont) },
                navigationIcon = {
                    IconButton(onClick = { onOpenDrawer() }) {
                        Icon(
                            Icons.Default.Menu,
                            contentDescription = stringResource(R.string.menu_content_description),
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color.Black)
        ) {
            LoadingDialog(showDialog = uiState.isLoading)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 10.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                    )
                    .padding(15.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                if (uiState.compName.isNotBlank()) {
                    Text(
                        text = uiState.compName,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = DefaultFont,
                        color = colorResource(R.color.colorAccent),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )
                }

                JudgeDetailsSection(uiState)

                Spacer(modifier = Modifier.height(15.dp))

                CompetitionTypeCard(uiState)

                Spacer(modifier = Modifier.height(25.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(45.dp)
                        .background(
                            color = colorResource(R.color.colorAccent),
                            shape = RoundedCornerShape(26.dp)
                        )
                        .clickable {
                            navController.navigate(Destinations.TeamListScreen.route)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.show_team_list),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = DefaultFont,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun JudgeDetailsSection(uiState: HomeUiState) {
    Column(modifier = Modifier.fillMaxWidth()) {
        DetailRow(label = stringResource(R.string.judge_name_label), value = uiState.judgeName)
        DetailRow(label = stringResource(R.string.type_label), value = uiState.judgeType)
        DetailRow(label = stringResource(R.string.gender_label), value = uiState.gender)
        DetailRow(label = stringResource(R.string.age_group_label), value = uiState.ageGroup)
        DetailRow(label = stringResource(R.string.location_label), value = uiState.location)
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = DefaultFont,
            color = Color.Black,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = DefaultFont,
            color = colorResource(R.color.colorAccent),
            modifier = Modifier.weight(2f)
        )
    }
}

@Composable
fun CompetitionTypeCard(uiState: HomeUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 5.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(colorResource(R.color.colorAccent))
                    .padding(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.competition_type),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                // Table Header
                Row(modifier = Modifier.fillMaxWidth()) {
                    TableHeaderCell(
                        text = stringResource(R.string.element_label),
                        modifier = Modifier.weight(1f)
                    )
                    TableHeaderCell(
                        text = stringResource(R.string.max_label),
                        modifier = Modifier.weight(1f)
                    )
                    TableHeaderCell(
                        text = stringResource(R.string.marks_label),
                        modifier = Modifier.weight(1f)
                    )
                }

                // Row A
                Row(modifier = Modifier.fillMaxWidth()) {
                    TableCell(text = "A", modifier = Modifier.weight(1f))
                    TableCell(text = uiState.maxA, modifier = Modifier.weight(1f))
                    TableCell(text = uiState.marksA, modifier = Modifier.weight(1f))
                }

                // Row B
                Row(modifier = Modifier.fillMaxWidth()) {
                    TableCell(text = "B", modifier = Modifier.weight(1f))
                    TableCell(text = uiState.maxB, modifier = Modifier.weight(1f))
                    TableCell(text = uiState.marksB, modifier = Modifier.weight(1f))
                }

                // Row C
                Row(modifier = Modifier.fillMaxWidth()) {
                    TableCell(text = "C", modifier = Modifier.weight(1f))
                    TableCell(text = uiState.maxC, modifier = Modifier.weight(1f))
                    TableCell(text = uiState.marksC, modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
fun TableHeaderCell(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(2.dp)
            .border(1.dp, Color.Gray, RoundedCornerShape(4.dp))
            .background(Color(0xFFE0E0E0), RoundedCornerShape(4.dp))
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun TableCell(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .padding(2.dp)
            .border(1.dp, colorResource(R.color.colorAccent), RoundedCornerShape(4.dp))
            .background(Color(0xFFFFF3E0), RoundedCornerShape(4.dp))
            .padding(6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )
    }
}
