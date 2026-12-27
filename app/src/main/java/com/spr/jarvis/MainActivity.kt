package com.spr.jarvis

import android.os.Bundle
import android.speech.tts.TextToSpeech
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Night = Color(0xFF101820)
private val Panel = Color(0xFF1B2933)
private val Mint = Color(0xFF8CE0C1)
private val SoftText = Color(0xFFB8C8CE)
private val StopRed = Color(0xFFE35D66)

class MainActivity : ComponentActivity() {
    private var jarvisTts: TextToSpeech? = null
    private var voiceReady by mutableStateOf(false)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        jarvisTts = TextToSpeech(this) { status ->
            voiceReady = status == TextToSpeech.SUCCESS
            if (status == TextToSpeech.SUCCESS) {
                jarvisTts?.language = Locale.getDefault()
            }
        }
        setContent {
            var emergencyStopped by rememberSaveable { mutableStateOf(false) }

            MaterialTheme(colorScheme = darkColorScheme(
                background = Night,
                surface = Panel,
                primary = Mint,
                onPrimary = Night,
                onBackground = Color.White,
                onSurface = Color.White
            )) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Night
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 24.dp, vertical = 28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "JARVIS",
                                color = Mint,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 3.sp
                            )
                            Text(
                                text = "PRIVATE • LOCAL FIRST",
                                color = SoftText,
                                fontSize = 10.sp,
                                letterSpacing = 1.sp
                            )
                        }

                        Spacer(Modifier.height(44.dp))

                        Box(
                            modifier = Modifier
                                .size(150.dp)
                                .background(Panel, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(112.dp)
                                    .background(Color(0xFF263C43), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("J", color = Mint, fontSize = 64.sp, fontWeight = FontWeight.Light)
                            }
                        }

                        Spacer(Modifier.height(26.dp))
                        Text(
                            text = if (emergencyStopped) "I'm safely paused." else "Hello. I'm here to help.",
                            color = Color.White,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = if (emergencyStopped)
                                "All JARVIS actions are paused. Nothing will start until you resume."
                            else
                                "Your assistant is ready when you are. I'll ask before using permissions or taking actions.",
                            color = SoftText,
                            fontSize = 14.sp,
                            lineHeight = 21.sp,
                            textAlign = TextAlign.Center
                        )

                        Spacer(Modifier.height(32.dp))

                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            color = Panel
                        ) {
                            Column(Modifier.padding(18.dp)) {
                                Text("SYSTEM STATUS", color = Mint, fontSize = 11.sp, letterSpacing = 1.5.sp)
                                Spacer(Modifier.height(12.dp))
                                StatusLine("Offline core", "Ready")
                                StatusLine("Microphone", "Not requested")
                                StatusLine("Internet", "Not requested")
                                StatusLine("AI model", "Not installed")
                            }
                        }

                        Spacer(Modifier.weight(1f))

                        Button(
                            onClick = {
                                if (!emergencyStopped && voiceReady) {
                                    jarvisTts?.speak(
                                        "Hello. I am JARVIS. My voice output is working.",
                                        TextToSpeech.QUEUE_FLUSH,
                                        null,
                                        "jarvis_voice_test"
                                    )
                                }
                            },
                            enabled = !emergencyStopped && voiceReady,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Mint,
                                contentColor = Night
                            )
                        ) {
                            Text(
                                if (voiceReady) "TEST JARVIS VOICE" else "VOICE ENGINE STARTING",
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(Modifier.height(10.dp))

                        Button(
                            onClick = { emergencyStopped = true; jarvisTts?.stop() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(58.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = StopRed,
                                contentColor = Color.White
                            )
                        ) {
                            Text("■   EMERGENCY STOP", fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        }

                        if (emergencyStopped) {
                            Spacer(Modifier.height(12.dp))
                            Button(
                                onClick = { emergencyStopped = false },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Mint,
                                    contentColor = Night
                                )
                            ) {
                                Text("Resume manually", fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(Modifier.height(14.dp))
                        Text(
                            text = "No permissions requested • No background activity",
                            color = SoftText,
                            fontSize = 11.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }

    override fun onDestroy() {
        jarvisTts?.stop()
        jarvisTts?.shutdown()
        jarvisTts = null
        super.onDestroy()
    }
}

@androidx.compose.runtime.Composable
private fun StatusLine(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, color = SoftText, fontSize = 13.sp)
        Text(value, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.Medium)
    }
}
