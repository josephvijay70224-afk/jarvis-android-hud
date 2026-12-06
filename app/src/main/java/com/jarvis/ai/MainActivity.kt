package com.jarvis.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            JarvisScreen()
        }
    }
}

@Composable
fun JarvisScreen() {
    var message by remember { mutableStateOf("Hello! I am JARVIS") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF050B18)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "J.A.R.V.I.S",
            color = Color.Cyan,
            fontSize = 36.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        Box(
            modifier = Modifier
                .size(180.dp)
                .background(Color(0xFF003B50), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("AI", color = Color.Cyan, fontSize = 50.sp)
        }

        Spacer(modifier = Modifier.height(30.dp))

        Text(message, color = Color.White, fontSize = 18.sp)

        Spacer(modifier = Modifier.height(25.dp))

        Button(onClick = {
            message = "JARVIS is ready!"
        }) {
            Text("START JARVIS")
        }
    }
}
