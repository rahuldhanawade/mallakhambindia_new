package com.teammates.mallakhambindia.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ExitToApp
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.navigation.Destinations
import com.teammates.mallakhambindia.ui.screens.homescreen.HomeScreenViewModel
import com.teammates.mallakhambindia.ui.screens.login.DefaultFont

@Composable
fun AppDrawerContent(
    navController: NavController,
    onCloseDrawer: () -> Unit,
    viewModel: HomeScreenViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    val versionName = remember {
        try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0.0"
        } catch (_: Exception) {
            "1.0.0"
        }
    }

    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Color.Black)
                .padding(20.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.mkcp_2021),
                    contentDescription = stringResource(
                        R.string.drawer_competition_logo_description
                    ),
                    modifier = Modifier
                        .size(90.dp)
                        .background(Color.Black),
                    contentScale = ContentScale.Inside
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.drawer_competition_title),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
            }
            Text(
                text = uiState.judgeName,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(top = 10.dp)
            )
        }

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.drawer_home), fontFamily = DefaultFont) },
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Home,
                    contentDescription = stringResource(R.string.drawer_home),
                    modifier = Modifier.padding(5.dp)
                )
            },
            selected = true,
            onClick = {
                onCloseDrawer()
            }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.drawer_about_us), fontFamily = DefaultFont) },
            icon = {
                Icon(
                    imageVector = Icons.Outlined.Info,
                    contentDescription = stringResource(R.string.drawer_about_us),
                    modifier = Modifier.padding(5.dp)
                )
            },
            selected = false,
            onClick = {
                onCloseDrawer()
            }
        )

        NavigationDrawerItem(
            label = { Text(stringResource(R.string.drawer_logout), fontFamily = DefaultFont) },
            icon = {
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ExitToApp,
                    contentDescription = stringResource(R.string.drawer_logout),
                    modifier = Modifier.padding(5.dp)
                )
            },
            selected = false,
            onClick = {
                onCloseDrawer()
                viewModel.logout()
                navController.navigate(Destinations.LoginScreen.route) {
                    popUpTo(0) { inclusive = true }
                }
            }
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = stringResource(R.string.version_format, versionName),
            fontSize = 14.sp,
            fontFamily = DefaultFont,
            color = Color.Black,
            modifier = Modifier.padding(16.dp)
        )
    }
}
