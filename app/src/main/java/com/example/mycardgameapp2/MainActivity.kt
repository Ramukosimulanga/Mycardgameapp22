package com.example.mycardgameapp2

import android.net.Uri
import android.os.Bundle
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.mycardgameapp2.ui.theme.MyCardGameApp2Theme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@Composable
fun VideoBackground(onFinished: (() -> Unit)? = null) {

    AndroidView(
        modifier = Modifier.fillMaxSize(),
        factory = { context ->

            VideoView(context).apply {

                val uri = Uri.parse(
                    "android.resource://${context.packageName}/${R.raw.background}"
                )

                setVideoURI(uri)

                setOnPreparedListener { mediaPlayer ->
                    mediaPlayer.setVolume(0f, 0f)
                }

                setOnCompletionListener {
                    onFinished?.invoke()
                }

                start()
            }
        }
    )
}


@Composable
fun ImageBackground(imageRes: Int) {
    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier.fillMaxSize()
    )
}


@Composable
fun ScreenWrapper(
    background: @Composable () -> Unit,
    content: @Composable () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {

        background()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
        )

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            content()
        }
    }
}


@Composable
fun WelcomeScreen(onFinish: () -> Unit) {

    val alphaAnim = remember { Animatable(0f) }
    val scaleAnim = remember { Animatable(0.8f) }

    LaunchedEffect(Unit) {
        launch { alphaAnim.animateTo(1f, tween(1500)) }
        launch { scaleAnim.animateTo(1f, tween(1500, easing = EaseOutBack)) }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        VideoBackground(onFinished = { onFinish() })

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.4f))
        )

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Welcome to My Card Game App",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier
                    .alpha(alphaAnim.value)
                    .scale(scaleAnim.value)
            )
        }
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {

            MyCardGameApp2Theme {

                var gameState by remember { mutableStateOf("WELCOME") }
                var currentIndex by remember { mutableStateOf(0) }
                var score by remember { mutableStateOf(0) }
                var feedback by remember { mutableStateOf("") }
                var isLoading by remember { mutableStateOf(false) }
                val scope = rememberCoroutineScope()

                val questions = listOf(
                    "Exercise daily to gain energy." to true,
                    "Drinking water improves focus." to true,
                    "Burning toast adds flavor." to false,
                    "Eating noodles saves time." to false
                )

                val currentQuestion = questions[currentIndex]

                val resultMessage =
                    if (score >= 3) "Great job"
                    else "Keep practicing"


                if (gameState == "WELCOME") {

                    WelcomeScreen {
                        gameState = "HOME"
                    }
                }

                else if (gameState == "HOME") {

                    ScreenWrapper(
                        background = { ImageBackground(R.drawable.aa) }
                    ) {

                        Button(
                            onClick = {
                                isLoading = true
                                scope.launch {
                                    delay(2000)
                                    isLoading = false
                                    gameState = "QUESTION"
                                }
                            },
                            enabled = !isLoading
                        ) {
                            Text(if (isLoading) "Loading..." else "Start Game")
                        }
                    }
                }

                else {

                    when (gameState) {

                        "QUESTION" -> ScreenWrapper(
                            background = { ImageBackground(R.drawable.bb) }
                        ) {

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                                Text(
                                    text = currentQuestion.first,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )

                                Spacer(modifier = Modifier.height(30.dp))

                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {

                                    Button(onClick = {
                                        feedback =
                                            if (currentQuestion.second) {
                                                score++
                                                "Correct"
                                            } else "Wrong"
                                        gameState = "RESULT"
                                    }) { Text("Hack") }

                                    Button(onClick = {
                                        feedback =
                                            if (!currentQuestion.second) {
                                                score++
                                                "Correct"
                                            } else "Wrong"
                                        gameState = "RESULT"
                                    }) { Text("Myth") }
                                }
                            }
                        }

                        "RESULT" -> ScreenWrapper(
                            background = { ImageBackground(R.drawable.cc) }
                        ) {

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                                Text(feedback, color = Color.White)

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    if (feedback == "Correct")
                                        "You got it right!"
                                    else "You got it wrong!",
                                    color = Color.White
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                Row {

                                    Button(onClick = {
                                        if (currentIndex < questions.size - 1) {
                                            currentIndex++
                                            gameState = "QUESTION"
                                        } else {
                                            gameState = "FINISHED"
                                        }
                                    }) { Text("Next") }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Button(onClick = { gameState = "FINISHED" }) {
                                        Text("Exit")
                                    }
                                }
                            }
                        }

                        "FINISHED" -> ScreenWrapper(
                            background = { ImageBackground(R.drawable.dd) }
                        ) {

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                                Text(
                                    "Final Score: $score / ${questions.size}",
                                    color = Color.White
                                )

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(resultMessage, color = Color.White)

                                Spacer(modifier = Modifier.height(20.dp))

                                Row {

                                    Button(onClick = {
                                        currentIndex = 0
                                        score = 0
                                        feedback = ""
                                        gameState = "QUESTION"
                                    }) { Text("Restart") }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Button(onClick = { gameState = "REVIEW" }) {
                                        Text("Review")
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Button(onClick = {
                                        currentIndex = 0
                                        score = 0
                                        feedback = ""
                                        gameState = "HOME"
                                    }) { Text("Home") }
                                }
                            }
                        }

                        // 🔥 NEW REVIEW LAYOUT (TIMELINE STYLE)
                        "REVIEW" -> ScreenWrapper(
                            background = { ImageBackground(R.drawable.ee) }
                        ) {

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(20.dp),
                                horizontalAlignment = Alignment.Start
                            ) {

                                Text(
                                    text = "Review Answers",
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color.White
                                )

                                Spacer(modifier = Modifier.height(25.dp))

                                questions.forEachIndexed { index, item ->

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.Top
                                    ) {

                                        Column(
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {

                                            Box(
                                                modifier = Modifier
                                                    .size(10.dp)
                                                    .background(
                                                        if (item.second) Color.Green else Color.Red,
                                                        shape = MaterialTheme.shapes.small
                                                    )
                                            )

                                            if (index != questions.lastIndex) {
                                                Spacer(modifier = Modifier.height(4.dp))

                                                Box(
                                                    modifier = Modifier
                                                        .width(2.dp)
                                                        .height(60.dp)
                                                        .background(Color.Gray)
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.width(12.dp))

                                        Column(
                                            modifier = Modifier.weight(1f)
                                        ) {

                                            Text(
                                                text = item.first,
                                                fontSize = 17.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White
                                            )

                                            Spacer(modifier = Modifier.height(4.dp))

                                            Text(
                                                text = "Answer: ${if (item.second) "True ✔" else "False ✖"}",
                                                fontSize = 14.sp,
                                                color = Color.LightGray
                                            )

                                            Spacer(modifier = Modifier.height(20.dp))
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.weight(1f))

                                Button(
                                    onClick = { gameState = "HOME" },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(55.dp)
                                ) {
                                    Text(
                                        text = "Back to Home",
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

