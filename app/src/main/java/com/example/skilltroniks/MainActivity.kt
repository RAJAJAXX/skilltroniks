package com.example.skilltroniks

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SkilltroniksTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Composable
fun HomeScreen() {
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        // 🔹 Background image
        Image(
            painter = painterResource(id = R.drawable.bg_robotics),
            contentDescription = "Robotics Background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop,
            alpha = 0.45f
        )

        // 🔹 SMALL ROUND LOGO TOP-RIGHT → OPEN WEBSITE
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 60.dp, end = 24.dp)   // konjam keela
                .size(56.dp)
                .clip(CircleShape)                   // perfect circle cut
                .background(Color(0x33000000))       // light dark halo
                .clickable {
                    val websiteIntent = Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.skilltroniks.org/")
                    )
                    context.startActivity(websiteIntent)
                },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.splash_logo),
                contentDescription = "Company Logo",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }

        // 🔹 MAIN CONTENT (TITLE + BUTTONS)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(vertical = 40.dp),
            verticalArrangement = Arrangement.SpaceEvenly,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ===== HEADER =====
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "SKILLTRONIKS ROBOTICS",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    color = Color(0xFF70A6FF),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                )

                Spacer(modifier = Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .width(260.dp)
                        .height(4.dp)
                        .background(
                            Color(0xFF4DA3FF),
                            shape = RoundedCornerShape(50)
                        )
                )
            }

            // ===== BUTTONS =====
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 100.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Button(
                    onClick = { openVideo(context, "https://YOUR_DOG_ROBOT_URL") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text("DOG ROBOT", fontSize = 20.sp)
                }

                Button(
                    onClick = { openVideo(context, "https://YOUR_HUMANOID_URL") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text("HUMANOID ROBOT", fontSize = 20.sp)
                }

                Button(
                    onClick = { openVideo(context, "https://YOUR_KITS_URL") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text("KITS", fontSize = 20.sp)
                }

                Button(
                    onClick = {
                        val intent = Intent(context, ProjectsActivity::class.java)
                        context.startActivity(intent)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                ) {
                    Text("PROJECTS", fontSize = 20.sp)
                }
            }
        }
    }
}

private fun openVideo(context: Context, url: String) {
    val intent = Intent(context, VideoActivity::class.java)
    intent.putExtra("videoUrl", url)
    context.startActivity(intent)
}

@Preview(showBackground = true)
@Composable
fun HomePreview() {
    SkilltroniksTheme {
        HomeScreen()
    }
}
