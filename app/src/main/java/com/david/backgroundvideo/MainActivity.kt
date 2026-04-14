package com.david.backgroundvideo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.david.backgroundvideo.feature.login.presentation.page.LoginPage
import com.david.backgroundvideo.feature.register.presentation.page.RegisterPage
import com.david.backgroundvideo.feature.video.presentation.page.VideoPage
import com.david.backgroundvideo.ui.theme.BackgroundVideoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var currentScreen by remember { mutableStateOf("login") }

            BackgroundVideoTheme {
                Box(modifier = Modifier.fillMaxSize()) {
                    VideoPage()

                    Box(modifier = Modifier
                        .fillMaxSize()
                        .blur(radius = 100.dp)
                        .background(Color.Black.copy(alpha = 0.8f))
                    )

                    Scaffold(containerColor = Color.Transparent) { innerPadding ->
                        Box(modifier = Modifier.padding(innerPadding)) {
                            if (currentScreen == "login") {
                                LoginPage(onRegisterClick = { currentScreen = "register" })
                            } else {
                                RegisterPage(onLoginClick = { currentScreen = "login" })
                            }
                        }
                    }
                }
            }
        }
    }
}