package com.lionsgift.demo

import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

private data class Gift(val name: String, val emoji: String, val cost: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { LionsGiftApp() }
    }
}

@Composable
private fun LionsGiftApp() {
    val gifts = listOf(
        Gift("Lion", "🦁", 150000),
        Gift("Galaxy", "🌌", 28000),
        Gift("Universe", "🌍", 44000),
        Gift("Rose", "🌹", 1),
        Gift("Heart", "❤️", 10),
        Gift("Crown", "👑", 500)
    )
    var coins by remember { mutableIntStateOf(500000) }
    var selected by remember { mutableStateOf<Gift?>(null) }
    var message by remember { mutableStateOf("Choose a demo gift below") }
    var showAnimation by remember { mutableStateOf(false) }

    val tone = remember { ToneGenerator(AudioManager.STREAM_MUSIC, 80) }
    DisposableEffect(Unit) {
        onDispose { tone.release() }
    }

    LaunchedEffect(showAnimation) {
        if (showAnimation) {
            delay(3200)
            showAnimation = false
        }
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFFFFC247),
            background = Color(0xFF101018),
            surface = Color(0xFF20202B)
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF101018))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🦁", fontSize = 30.sp)
                    Spacer(Modifier.width(8.dp))
                    Column {
                        Text("LIONS GIFT", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
                        Text("Gift simulator • Demo only", color = Color(0xFFB8B8C8), fontSize = 12.sp)
                    }
                    Spacer(Modifier.weight(1f))
                    Surface(color = Color(0xFF292638), shape = RoundedCornerShape(20.dp)) {
                        Text("🪙 $coins", color = Color(0xFFFFD36B), modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(Modifier.height(18.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .background(
                            Brush.verticalGradient(listOf(Color(0xFF34234D), Color(0xFF171827), Color(0xFF111119))),
                            RoundedCornerShape(24.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("LIVE DEMO", color = Color(0xFFFFD36B), fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                        Spacer(Modifier.height(20.dp))
                        Text("🎥", fontSize = 54.sp)
                        Spacer(Modifier.height(10.dp))
                        Text("Lions Gift Live Room", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(14.dp))
                        Text(message, color = Color(0xFFD2D0DF), textAlign = TextAlign.Center, fontSize = 13.sp)
                    }
                    Surface(
                        modifier = Modifier.align(Alignment.BottomStart).padding(12.dp),
                        color = Color(0x66000000),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Row(Modifier.padding(horizontal = 10.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Favorite, contentDescription = null, tint = Color(0xFFFF6B8A), modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(5.dp))
                            Text("Demo viewers: 128", color = Color.White, fontSize = 11.sp)
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Text("GIFT COLLECTION", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Spacer(Modifier.height(8.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.height(190.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(gifts) { gift ->
                        Card(
                            onClick = {
                                selected = gift
                                if (coins >= gift.cost) {
                                    coins -= gift.cost
                                    message = "Demo gift: ${gift.name} • ${gift.cost} coins"
                                    showAnimation = true
                                    tone.startTone(ToneGenerator.TONE_PROP_ACK, 450)
                                } else {
                                    message = "Not enough demo coins"
                                    tone.startTone(ToneGenerator.TONE_PROP_NACK, 250)
                                }
                            },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF252432)),
                            shape = RoundedCornerShape(16.dp)
                        ) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(gift.emoji, fontSize = 30.sp)
                                Text(gift.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 12.sp)
                                Text("🪙 ${gift.cost}", color = Color(0xFFFFD36B), fontSize = 10.sp)
                            }
                        }
                    }
                }
                Text(
                    "Independent demo only. Coins, viewers and gifts are fictional and are not connected to TikTok.",
                    color = Color(0xFF9A99A8),
                    fontSize = 10.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp)
                )
            }

            AnimatedVisibility(
                visible = showAnimation,
                modifier = Modifier.fillMaxSize(),
                enter = fadeIn(tween(180)) + scaleIn(initialScale = 0.92f, animationSpec = tween(220)),
                exit = fadeOut(tween(450)) + scaleOut(targetScale = 1.08f, animationSpec = tween(450))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xE6100C1B)),
                    contentAlignment = Alignment.Center
                ) {
                    val transition = rememberInfiniteTransition(label = "giftPulse")
                    val pulse by transition.animateFloat(
                        initialValue = 0.88f,
                        targetValue = 1.12f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(480, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "pulse"
                    )
                    val spin by transition.animateFloat(
                        initialValue = -7f,
                        targetValue = 7f,
                        animationSpec = infiniteRepeatable(
                            animation = tween(700, easing = FastOutSlowInEasing),
                            repeatMode = RepeatMode.Reverse
                        ),
                        label = "spin"
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🎁 SPECIAL GIFT", color = Color(0xFFFFD36B), fontWeight = FontWeight.ExtraBold, fontSize = 17.sp, letterSpacing = 2.sp)
                        Spacer(Modifier.height(22.dp))
                        Text(
                            selected?.emoji ?: "🦁",
                            fontSize = 128.sp,
                            modifier = Modifier.scale(pulse).rotate(spin)
                        )
                        Spacer(Modifier.height(18.dp))
                        Text("${selected?.name ?: "Gift"} SENT!", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.height(8.dp))
                        Text("Lions Gift • Demo animation", color = Color(0xFFFFD36B), fontSize = 14.sp)
                    }
                }
            }
        }
    }
}
