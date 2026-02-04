package com.example.mycmpphoneapplication

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import coil3.compose.AsyncImage
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource

import mycmpphoneapplication.composeapp.generated.resources.Res
import mycmpphoneapplication.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(true) }
        var greeting by remember { mutableStateOf("Loading...") }
        // ✅ 创建一个协程作用域，绑定到Composable的生命周期
        val scope = rememberCoroutineScope()
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = {
//                showContent = !showContent
                scope.launch {
                    greeting = Greeting().greet()
                }
            }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    AsyncImage(
                        model = "https://cdn.prod.website-files.com/66ce0d4afd51b9abc525c513/68557105ad925c27b4bef468_kotlin-kmp-compose-multiplatform.png",
                        placeholder = painterResource(Res.drawable.compose_multiplatform),
                        contentDescription = null,
                    )
                    Text("Compose: $greeting")
                }
            }
        }
    }
}