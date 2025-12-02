package com.example.skilltroniks

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity

class VideoActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_video)

        val url = intent.getStringExtra("videoUrl")

        val webView = findViewById<WebView>(R.id.videoWebView)
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()

        if (url != null) {
            webView.loadUrl(url)
        }
    }
}
