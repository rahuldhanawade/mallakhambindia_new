package com.teammates.mallakhambindia.ui.screens.login

import android.os.Build
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.teammates.mallakhambindia.R
import com.teammates.mallakhambindia.navigation.Destinations
import com.teammates.mallakhambindia.ui.components.LoadingDialog
import java.util.Calendar

val DefaultFont = FontFamily(Font(R.font.calibri_regular))

val currentYear: Int = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    java.time.Year.now().value
} else {
    Calendar.getInstance().get(Calendar.YEAR)
}

@Preview
@Composable
fun LoginScreen(
    navController: NavController? = null,
    viewModel: LoginScreenViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val navigateToHome by viewModel.navigateToHome.observeAsState(false)
    val isLoading by viewModel.isLoading.collectAsState()

    LaunchedEffect(navigateToHome) {
        if (navigateToHome) {
            navController?.navigate(Destinations.HomeScreen.route) {
                popUpTo(Destinations.LoginScreen.route) { inclusive = true }
            }
            viewModel.resetNavigation()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.toastMessage.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
        }
    }

    val versionName = remember {
        try {
            context.packageManager.getPackageInfo(context.packageName, 0).versionName ?: "1.0.0"
        } catch (_: Exception) {
            "1.0.0"
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(id = R.color.login_bk_color))
    ) {
        LoadingDialog(showDialog = isLoading)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            HeaderSection()
            Spacer(modifier = Modifier.height(20.dp))
            LoginCard(viewModel)
            Spacer(modifier = Modifier.height(15.dp))
            LoginButton(viewModel)
            Spacer(modifier = Modifier.height(30.dp))
            FooterSection()
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.version_format, versionName),
                fontSize = 14.sp,
                fontFamily = DefaultFont,
                color = colorResource(R.color.black)
            )
        }
    }
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.login_header),
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = DefaultFont,
            color = colorResource(R.color.black),
            modifier = Modifier.weight(1f)
        )
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = stringResource(R.string.logo_content_description),
            modifier = Modifier
                .weight(1f)
                .height(200.dp)
                .padding(20.dp)
        )
    }
}

@Composable
fun LoginCard(viewModel: LoginScreenViewModel) {
    val email by viewModel.email.collectAsState()
    val password by viewModel.password.collectAsState()
    val isEmailValid by viewModel.isEmailValid.collectAsState()
    val isPasswordValid by viewModel.isPasswordValid.collectAsState()

    var passwordVisible by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 3.dp, vertical = 20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        shape = RoundedCornerShape(10.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(10.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = email,
                onValueChange = { viewModel.onEmailChange(it) },
                label = { Text(stringResource(R.string.username_hint), fontFamily = DefaultFont) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_man_user),
                        contentDescription = stringResource(R.string.user_icon_content_description),
                        modifier = Modifier.size(20.dp)
                    )
                },
                isError = !isEmailValid,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            if (!isEmailValid) {
                Text(
                    text = stringResource(R.string.invalid_user_id),
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { viewModel.onPasswordChange(it) },
                label = { Text(stringResource(R.string.password_hint), fontFamily = DefaultFont) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_lock_outline),
                        contentDescription = stringResource(
                            R.string.password_icon_content_description
                        ),
                        modifier = Modifier.size(20.dp)
                    )
                },
                trailingIcon = {
                    val icon = if (passwordVisible) {
                        R.drawable.ic_lock_outline
                    } else {
                        R.drawable.ic_lock_outline
                    }
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            painter = painterResource(id = icon),
                            contentDescription = stringResource(
                                R.string.toggle_password_visibility_content_description
                            )
                        )
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                isError = !isPasswordValid,
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            if (!isPasswordValid) {
                Text(
                    text = stringResource(R.string.invalid_password),
                    color = Color.Red,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
fun LoginButton(viewModel: LoginScreenViewModel) {
    val isLoginEnabled by viewModel.isLoginEnabled.collectAsState()

    Box(
        modifier = Modifier
            .width(182.dp)
            .height(40.dp)
            .background(
                color = if (isLoginEnabled) colorResource(id = R.color.colorAccent) else Color.Gray,
                shape = RoundedCornerShape(26.dp)
            )
            .padding(10.dp)
            .clickable(enabled = isLoginEnabled) { viewModel.onLogin() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.login_button),
            fontSize = 16.sp,
            fontFamily = DefaultFont,
            color = Color.White
        )
    }
}

@Composable
fun FooterSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Box(
            modifier = Modifier.weight(3f).height(1.dp).background(
                colorResource(id = R.color.colorPrimaryDark)
            )
        )
        Row(
            modifier = Modifier.weight(6f),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.copyright_prefix),
                fontSize = 12.sp,
                fontFamily = DefaultFont,
                color = colorResource(id = R.color.black)
            )
            Text(
                text = stringResource(R.string.copyright_year_range, currentYear),
                fontSize = 12.sp,
                fontFamily = DefaultFont,
                color = colorResource(id = R.color.colorAccent)
            )
            Text(
                text = stringResource(R.string.copyright_suffix),
                fontSize = 12.sp,
                fontFamily = DefaultFont,
                color = colorResource(id = R.color.black)
            )
        }
        Box(
            modifier = Modifier.weight(3f).height(1.dp).background(
                colorResource(id = R.color.colorPrimaryDark)
            )
        )
    }
}
