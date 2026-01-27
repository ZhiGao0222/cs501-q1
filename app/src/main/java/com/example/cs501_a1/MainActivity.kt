package com.example.cs501_a1

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FirstAppScreen()
        }
    }
}

@Composable
fun FirstAppScreen() {
    var clickCount by remember { mutableIntStateOf(0) }

    val message = if (clickCount == 0) {
        "Hello! I'm Zhi Gao, a CS student."
    } else {
        "You clicked $clickCount time${if (clickCount > 1) "s" else ""}!"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = message,
            fontSize = 20.sp
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { clickCount++ }) {
            Text("Click Me")
        }
    }
}