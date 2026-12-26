package com.minialan.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.content.SharedPreferences

class MainActivity : Activity() {
    private lateinit var prefs: SharedPreferences
    private lateinit var web: WebView
    private lateinit var urlInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        prefs = getSharedPreferences("mini_alan", MODE_PRIVATE)
        val saved = prefs.getString("server_url", "") ?: ""

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.rgb(10, 15, 28))
            setPadding(18, 22, 18, 12)
            // Keep content clear of the status bar, navigation bar and keyboard
            setOnApplyWindowInsetsListener { view, insets ->
                @Suppress("DEPRECATION")
                view.setPadding(
                    18 + insets.systemWindowInsetLeft,
                    22 + insets.systemWindowInsetTop,
                    18 + insets.systemWindowInsetRight,
                    12 + insets.systemWindowInsetBottom
                )
                insets
            }
        }
        val title = TextView(this).apply {
            text = "MINI ALAN"
            textSize = 23f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 14)
        }
        urlInput = EditText(this).apply {
            hint = "Enter Mini Alan server URL"
            setSingleLine(true)
            setTextColor(Color.WHITE)
            setHintTextColor(Color.LTGRAY)
            setText(saved)
        }
        val connect = Button(this).apply {
            text = "CONNECT"
            setOnClickListener {
                val url = urlInput.text.toString().trim()
                if (url.startsWith("https://") || url == "http://127.0.0.1:5000") {
                    prefs.edit().putString("server_url", url).apply()
                    web.loadUrl(url)
                } else {
                    urlInput.error = "Enter a valid server URL"
                }
            }
        }
        web = WebView(this).apply {
            setBackgroundColor(Color.rgb(10, 15, 28))
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webViewClient = WebViewClient()
        }
        root.addView(title, LinearLayout.LayoutParams(-1, -2))
        root.addView(urlInput, LinearLayout.LayoutParams(-1, -2))
        root.addView(connect, LinearLayout.LayoutParams(-1, -2))
        root.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
        if (saved.startsWith("https://") || saved == "http://127.0.0.1:5000") web.loadUrl(saved)
    }

    @Deprecated("Deprecated in Android")
    override fun onBackPressed() {
        if (::web.isInitialized && web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
