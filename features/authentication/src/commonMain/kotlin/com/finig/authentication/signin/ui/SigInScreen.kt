package com.finig.authentication.signin.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.finig.authentication.signin.event.NavigationPostEvent
import com.finig.authentication.signin.event.NavigationReqEvent
import com.finig.designsystem.components.Center
import com.finig.designsystem.components.CenteredCursorTextField
import com.finig.designsystem.components.LoadingView
import kotlin_multiplatform.features.authentication.generated.resources.Res
import kotlin_multiplatform.features.authentication.generated.resources.nonghyup_logo
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SigInScreen(
    onNavigate: (NavigationPostEvent) -> Unit,
    viewModel: SigInViewModel = koinViewModel()
) {
    val loginState by viewModel.loginUiState.collectAsState()

    var username by remember { mutableStateOf("chamroeurn_soeurn_1") }
    var passcode by remember { mutableStateOf("123456") }

    LaunchedEffect(Unit) {
        viewModel.navigationEvents.collect { event ->
            onNavigate.invoke(event)
        }
    }

    LoadingView(loginState.isLoading) {
        Box(Modifier.fillMaxSize().background(Color(0xFF0A53C8)).fillMaxWidth(0.8f)) {
            Center {
                Column(Modifier.fillMaxWidth(0.9f), horizontalAlignment = Alignment.CenterHorizontally) {

                    Image(
                        painter = painterResource(Res.drawable.nonghyup_logo),
                        contentDescription = "Logo",
                        modifier = Modifier.size(120.dp)
                    )
                    Spacer(modifier = Modifier.height(50.dp))

                    CenteredCursorTextField(
                        value = username,
                        onValueChange = { username = it },
                        placeholder = "Username"
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Password Field
                    CenteredCursorTextField(
                        value = passcode,
                        onValueChange = { passcode = it },
                        placeholder = "Passcode"
                    )
                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { viewModel.action(NavigationReqEvent.ClickLogin(username, passcode)) }, modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(6.dp)
                    ) {
                        Text("Login")
                    }
                }
            }

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(70.dp).align(Alignment.BottomCenter),
                shape = RoundedCornerShape(0.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )
            ) {
                Text("Register")
            }
        }
    }
}
