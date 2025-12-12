package com.finig.multiplatform.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin_multiplatform.composeapp.generated.resources.Res
import kotlin_multiplatform.composeapp.generated.resources.nonghyup
import kotlinx.coroutines.delay
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SplashScreen(
    onNavigate: () -> Unit,
    viewModel: SplashVM = koinViewModel()
) {

    LaunchedEffect(key1 = true) {
        delay(2000L)
        onNavigate.invoke()
    }

    Box(Modifier.fillMaxSize().background(Color(0xFF0A53C8)).fillMaxWidth(0.8f)) {
        Center {
            Box(Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(Res.drawable.nonghyup),
                        contentDescription = "Logo",
                        modifier = Modifier.fillMaxWidth(0.9f)
                    )
                }
            }
            Spacer(modifier = Modifier.padding(top = 100.dp))
        }
        Text(text = "© 2024 NongHyup Finance. All Rights Reserved.", fontSize = 12.sp, modifier = Modifier.align(Alignment.BottomCenter).padding(20.dp), color = Color.White)
    }
}

@Composable
private fun Center(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        content = content
    )
}