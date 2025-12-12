package com.finig.home.ui

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.finig.designsystem.components.LoadingView
import com.finig.home.viewmodel.HomeVM
import kotlin_multiplatform.features.home.generated.resources.Res
import kotlin_multiplatform.features.home.generated.resources.announcement
import kotlin_multiplatform.features.home.generated.resources.apply_Loan
import kotlin_multiplatform.features.home.generated.resources.call
import kotlin_multiplatform.features.home.generated.resources.loan
import kotlin_multiplatform.features.home.generated.resources.locator
import kotlin_multiplatform.features.home.generated.resources.nonghyup
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigate: (Any) -> Unit,
    viewModel: HomeVM = koinViewModel()
) {
    val loginState by viewModel.loginUiState.collectAsState()

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(Modifier.height(12.dp))
                Text("Home", modifier = Modifier.padding(16.dp))
                Text("Profile", modifier = Modifier.padding(16.dp))
                Text("Settings", modifier = Modifier.padding(16.dp))
            }
        }
    ) {
        Scaffold(
            containerColor = Color(0xFF0A53C8),
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF0A53C8),
                        titleContentColor = Color.White
                    ),
                    title = {
                        Image(
                            modifier = Modifier.width(250.dp),
                            painter = painterResource(Res.drawable.nonghyup),
                            contentDescription = "Logo"
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch { drawerState.open() }
                        }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu", tint = Color.White)
                        }
                    }
                )
            }
        ) { innerPadding ->
            LoadingView(loginState.isLoading) {
                Column(Modifier.fillMaxSize().padding(innerPadding)) {
                    Row(
                        Modifier.fillMaxWidth().background(Color.White.copy(alpha = 0.3f)).padding(start = 5.dp, top = 7.dp, bottom = 7.dp, end = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(Modifier.weight(1.1f).fillMaxWidth()) {
                            Text(modifier = Modifier.align(Alignment.TopCenter), text = "Exchange Rate 4,050.0", color = Color.White, fontSize = 13.sp)
                        }
                        Box(Modifier.weight(1f).fillMaxWidth()) {
                            Text(modifier = Modifier.align(Alignment.TopCenter), text = "Buy 4,020.0", color = Color.White, fontSize = 13.sp)
                        }
                        Box(Modifier.weight(1f).fillMaxWidth()) {
                            Text(modifier = Modifier.align(Alignment.TopCenter), text = "Sell 4,080.0", color = Color.White, fontSize = 13.sp)
                        }
                    }

                    AsyncImage(
                        model = "https://media.newyorker.com/photos/638e681ad542e53ed937be8b/master/pass/Hogan-Shouts-House.jpg",
                        contentDescription = "Test",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier.fillMaxWidth().height(200.dp)
                    )
                    Spacer(Modifier.height(20.dp))
                    LazyVerticalGrid(
                        modifier = Modifier.fillMaxWidth().padding(top = 15.dp, bottom = 30.dp, start = 20.dp, end = 20.dp),
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.Center,
                        verticalArrangement = Arrangement.Center
                    ) {
                        item {
                            MenuCard(drawBottom = true, drawRight = true, text = "Loan Request", resource = Res.drawable.apply_Loan)
                        }
                        item {
                            MenuCard(drawBottom = true, drawRight = false, text = "Loan", resource = Res.drawable.loan)
                        }
                        item {
                            MenuCard(drawBottom = false, drawRight = true, text = "Location", resource = Res.drawable.locator)
                        }
                        item {
                            MenuCard(drawBottom = false, drawRight = false, text = "Announcement", resource = Res.drawable.announcement)
                        }
                    }

                    Spacer(Modifier.height(50.dp))

                    Button(
                        onClick = {  }, modifier = Modifier.fillMaxWidth().height(50.dp).padding(start = 20.dp, end = 20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Blue, contentColor = Color.White)
                    ) {
                       Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                           Image(
                               painter = painterResource(Res.drawable.call),
                               contentDescription = "Logo",
                               modifier = Modifier.size(20.dp)
                           )
                           Spacer(Modifier.width(5.dp))
                           Text("Contact Us")
                       }
                    }
                }
            }
        }
    }
}

@Composable
private fun MenuCard(
    text: String,
    drawBottom: Boolean = true,
    drawRight: Boolean = true,
    resource: DrawableResource
) {

    val modifier = Modifier.drawBehind {
        val strokeWidth = 2.dp.toPx()
        val lineColor = Color.White.copy(alpha = 0.3f)

        if (drawRight) {
            drawLine(
                color = lineColor,
                start = Offset(size.width, 0f),
                end = Offset(size.width, size.height),
                strokeWidth = strokeWidth
            )
        }

        if (drawBottom) {
            drawLine(
                color = lineColor,
                start = Offset(0f, size.height),
                end = Offset(size.width, size.height),
                strokeWidth = strokeWidth
            )
        }
    }

    Box(modifier.fillMaxWidth()) {
        Column(Modifier.fillMaxWidth().padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Image(
                painter = painterResource(resource),
                contentDescription = "Logo",
                modifier = Modifier.size(80.dp)
            )
            Text(text, color = Color.White)
        }
    }
}

