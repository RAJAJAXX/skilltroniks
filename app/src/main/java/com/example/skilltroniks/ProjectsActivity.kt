package com.example.skilltroniks

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.skilltroniks.ui.theme.SkilltroniksTheme

class ProjectsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SkilltroniksTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ProjectsScreen()
                }
            }
        }
    }
}

@Composable
fun ProjectsScreen() {
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_robotics),
            contentDescription = "Projects background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.45f
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 40.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 🔹 PREMIUM PROJECT TITLE (glow + side bars)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {

                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(3.dp)
                        .background(Color(0xFF4DA3FF), RoundedCornerShape(50))
                )

                Text(
                    text = "PROJECT VIDEOS",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF70A6FF),
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .padding(horizontal = 12.dp)
                        .shadow(
                            elevation = 20.dp,
                            shape = RoundedCornerShape(0.dp),
                            ambientColor = Color(0xFF4DA3FF),
                            spotColor = Color(0xFF4DA3FF)
                        )
                )

                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(3.dp)
                        .background(Color(0xFF4DA3FF), RoundedCornerShape(50))
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 120.dp),
                verticalArrangement = Arrangement.spacedBy(25.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Button(
                    onClick = {
                        openProjectVideo(
                            context,
                            "https://YOUR_LINE_FOLLOWER_URL"
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp)
                ) {
                    Text(
                        text = "LINE FOLLOWER ROBOT",
                        fontSize = 20.sp
                    )
                }

                Button(
                    onClick = {
                        openProjectVideo(
                            context,
                            "https://YOUR_JOYSTICK_ROBOT_URL"
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp)
                ) {
                    Text(
                        text = "JOYSTICK ROBOT",
                        fontSize = 20.sp
                    )
                }

                Button(
                    onClick = {
                        openProjectVideo(
                            context,
                            "https://YOUR_OBSTACLE_AVOIDANCE_URL"
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(65.dp)
                ) {
                    Text(
                        text = "OBSTACLE AVOIDANCE",
                        fontSize = 20.sp
                    )
                }
            }
        }
    }
}

private fun openProjectVideo(context: Context, url: String) {
    val intent = Intent(context, VideoActivity::class.java)
    intent.putExtra("videoUrl", url)
    context.startActivity(intent)
}

@Preview(showBackground = true)
@Composable
fun ProjectsPreview() {
    SkilltroniksTheme {
        ProjectsScreen()
    }
}
