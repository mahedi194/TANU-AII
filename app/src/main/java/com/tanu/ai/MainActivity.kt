
package com.tanu.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF070812)
private val SurfaceDark = Color(0xFF101323)
private val Purple = Color(0xFF7767FF)
private val Cyan = Color(0xFF29D9E8)
private val White = Color(0xFFF7F7FF)
private val Muted = Color(0xFF9296AB)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            TanuTheme {
                TanuHomeScreen()
            }
        }
    }
}

@Composable
fun TanuTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Purple,
            secondary = Cyan,
            background = Background,
            surface = SurfaceDark,
            onBackground = White,
            onSurface = White
        ),
        content = content
    )
}

@Composable
fun TanuHomeScreen() {

    var message by remember { mutableStateOf("") }
    var selectedProvider by remember {
        mutableStateOf("Gemini")
    }

    var messages by remember {
        mutableStateOf(listOf<String>())
    }

    var voiceScreen by remember {
        mutableStateOf(false)
    }

    var settingsScreen by remember {
        mutableStateOf(false)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(14.dp))

            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(Purple, Cyan)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = "TANU AI",
                            tint = White,
                            modifier = Modifier.size(25.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(11.dp))

                    Column {
                        Text(
                            text = "TANU AI",
                            color = White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = "PERSONAL ASSISTANT",
                            color = Muted,
                            fontSize = 9.sp,
                            letterSpacing = 1.5.sp
                        )
                    }
                }

                IconButton(
                    onClick = {
                        settingsScreen = !settingsScreen
                    }
                ) {
                    Icon(
                        Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = White
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Provider Selector
            Row(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(SurfaceDark)
                    .padding(5.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                listOf("Gemini", "Groq").forEach { provider ->

                    val selected = selectedProvider == provider

                    Surface(
                        onClick = {
                            selectedProvider = provider
                        },
                        color = if (selected) Purple else Color.Transparent,
                        shape = CircleShape
                    ) {
                        Text(
                            text = provider,
                            modifier = Modifier.padding(
                                horizontal = 18.dp,
                                vertical = 9.dp
                            ),
                            color = White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(35.dp))

            // Assistant Greeting
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .size(118.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    Color(0xFF4936C7),
                                    Color(0xFF142C63),
                                    Color(0xFF087C8A)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {

                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = "Assistant Orb",
                        tint = White,
                        modifier = Modifier.size(52.dp)
                    )
                }

                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "Hello, I'm TANU",
                    color = White,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(9.dp))

                Text(
                    text = "Your personal AI assistant.",
                    color = Muted,
                    fontSize = 14.sp
                )

                Text(
                    text = "How can I help you today?",
                    color = Muted,
                    fontSize = 14.sp
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // Chat Messages
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(messages) { item ->

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {

                        Text(
                            text = item,
                            color = White,
                            modifier = Modifier
                                .clip(
                                    RoundedCornerShape(
                                        topStart = 18.dp,
                                        topEnd = 18.dp,
                                        bottomStart = 18.dp,
                                        bottomEnd = 5.dp
                                    )
                                )
                                .background(SurfaceDark)
                                .padding(14.dp)
                        )
                    }
                }
            }

            // Voice and Chat Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {

                TextButton(
                    onClick = {
                        voiceScreen = true
                    }
                ) {
                    Icon(
                        Icons.Default.Mic,
                        contentDescription = null,
                        tint = Cyan
                    )

                    Spacer(modifier = Modifier.width(7.dp))

                    Text(
                        "Voice Assistant",
                        color = Cyan
                    )
                }
            }

            // Chat Input
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 14.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(SurfaceDark)
                    .padding(horizontal = 14.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                BasicTextField(
                    value = message,
                    onValueChange = {
                        message = it
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(vertical = 12.dp),
                    singleLine = true,
                    textStyle = androidx.compose.ui.text.TextStyle(
                        color = White,
                        fontSize = 14.sp
                    ),
                    decorationBox = { innerTextField ->
                        Box {
                            if (message.isEmpty()) {
                                Text(
                                    "Message TANU...",
                                    color = Muted,
                                    fontSize = 14.sp
                                )
                            }
                            innerTextField()
                        }
                    }
                )

                IconButton(
                    onClick = {
                        if (message.isNotBlank()) {
                            messages = messages + message.trim()
                            message = ""
                        }
                    }
                ) {
                    Icon(
                        Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Purple
                    )
                }
            }
        }

        // Temporary Settings Screen
        if (settingsScreen) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Background
            ) {
                Column(
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(24.dp)
                ) {
                    IconButton(
                        onClick = {
                            settingsScreen = false
                        }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = White
                        )
                    }

                    Text(
                        "TANU Settings",
                        color = White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        "AI configuration will be added in the next phases.",
                        color = Muted
                    )
                }
            }
        }

        // Temporary Voice Screen
        if (voiceScreen) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = Background
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                        .navigationBarsPadding()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    IconButton(
                        onClick = {
                            voiceScreen = false
                        },
                        modifier = Modifier.align(Alignment.Start)
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = White
                        )
                    }

                    Spacer(modifier = Modifier.height(50.dp))

                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.linearGradient(
                                    listOf(Purple, Cyan)
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Default.GraphicEq,
                            contentDescription = "Voice",
                            tint = White,
                            modifier = Modifier.size(65.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    Text(
                        "TANU Voice Assistant",
                        color = White,
                        fontSize = 23.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "Voice functionality will be connected in the voice phase.",
                        color = Muted
                    )

                    Spacer(modifier = Modifier.height(40.dp))

                    Button(
                        onClick = {
                            voiceScreen = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Purple
                        )
                    ) {
                        Text("Close Voice Screen")
                    }
                }
            }
        }
    }
}
