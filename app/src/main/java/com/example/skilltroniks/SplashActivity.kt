package com.example.skilltroniks

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.ImageView
import androidx.activity.ComponentActivity

class SplashActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // 1) find image view
        val logoImage = findViewById<ImageView>(R.id.logoImage)

        // 2) start smaller, then zoom-in
        logoImage.scaleX = 0.8f
        logoImage.scaleY = 0.8f

        logoImage.animate()
            .scaleX(1.05f)
            .scaleY(1.05f)
            .setDuration(1500)   // 1.5 sec zoom
            .start()

        // 3) after 2 seconds, go to main screen
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }, 2000)
    }
}
