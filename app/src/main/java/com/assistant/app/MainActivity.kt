
package com.example.aiapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                VirtualHomeScreen()
            }
        }
    }
}

@Composable
fun VirtualHomeScreen() {
    val background = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF101A35),
            Color(0xFF252044),
            Color(0xFF101827)
        )
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF101A35)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(background)
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "MY VIRTUAL HOME",
                    color = Color(0xFFB9C8FF),
                    fontSize = 14.sp,
                    letterSpacing = 3.sp
                )

                Text(
                    text = "Kittu & Kitty",
                    color = Color.White,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 14.dp)
                )

                Text(
                    text = "Your little AI companions are waiting!",
                    color = Color(0xFFD5D9EA),
                    fontSize = 15.sp,
                    modifier = Modifier.padding(top = 10.dp)
                )

                Text(
                    text = "🐱     🐱",
                    fontSize = 64.sp,
                    modifier = Modifier.padding(top = 40.dp, bottom = 30.dp)
                )

                Text(
                    text = "3D VIRTUAL WORLD",
                    color = Color(0xFF9FB5FF),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Our virtual home is being prepared...",
                    color = Color.LightGray,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
        }
    }
}
</Composable>
