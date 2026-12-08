package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF252238)
private val Muted = Color(0xFF777489)
private val Lilac = Color(0xFF7357D9)
private val Canvas = Color(0xFFF7F5FC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MyAppTheme { CounterScreen() } }
    }
}

@Composable
private fun MyAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Lilac,
            onPrimary = Color.White,
            secondary = Color(0xFFE7E0FF),
            background = Canvas,
            surface = Color.White,
            onSurface = Ink
        ),
        content = content
    )
}

@Composable
private fun CounterScreen() {
    var count by rememberSaveable { mutableIntStateOf(0) }
    val animatedCount by animateIntAsState(count, animationSpec = spring(), label = "counter")

    Surface(modifier = Modifier.fillMaxSize(), color = Canvas) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val horizontalPadding = if (maxWidth < 400.dp) 24.dp else 40.dp
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = horizontalPadding, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text("MY LITTLE SPACE", color = Lilac, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Spacer(Modifier.height(6.dp))
                        Text("Counter", color = Ink, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    }
                    Box(
                        modifier = Modifier.size(48.dp).background(Color(0xFFE9E3FA), CircleShape),
                        contentAlignment = Alignment.Center
                    ) { Text("✦", color = Lilac, fontSize = 23.sp) }
                }

                Spacer(Modifier.height(32.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 34.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("YOUR COUNT", color = Muted, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 2.sp)
                        Spacer(Modifier.height(12.dp))
                        Text(
                            text = animatedCount.toString(),
                            color = Ink,
                            fontSize = if (maxWidth < 360.dp) 72.sp else 88.sp,
                            lineHeight = 96.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = when {
                                count == 0 -> "Every great thing starts at one."
                                count == 1 -> "A lovely start — keep going!"
                                else -> "You're doing great. Keep it up!"
                            },
                            color = Muted,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(32.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Button(
                                onClick = { if (count > 0) count-- },
                                modifier = Modifier.weight(1f).height(58.dp),
                                shape = RoundedCornerShape(18.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF0EDFA), contentColor = Lilac)
                            ) { Text("−", fontSize = 28.sp, fontWeight = FontWeight.Medium) }
                            Button(
                                onClick = { count++ },
                                modifier = Modifier.weight(1f).height(58.dp),
                                shape = RoundedCornerShape(18.dp)
                            ) { Text("+", fontSize = 28.sp, fontWeight = FontWeight.Medium) }
                        }
                    }
                }
                Spacer(Modifier.height(20.dp))
                Button(
                    onClick = { count = 0 },
                    colors = ButtonDefaults.textButtonColors(contentColor = Muted)
                ) { Text("Reset counter") }
                Spacer(Modifier.height(24.dp))
                Text("A little progress, one tap at a time.", color = Muted, fontSize = 13.sp, textAlign = TextAlign.Center)
            }
        }
    }
}
