package com.felipemarx.astral

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(10, 8, 20)
        window.navigationBarColor = Color.rgb(10, 8, 20)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 64, 32, 32)
            setBackgroundColor(Color.rgb(10, 8, 20))
        }

        val title = TextView(this).apply {
            text = "ASTRAL"
            textSize = 36f
            setTextColor(Color.rgb(170, 110, 255))
        }

        val subtitle = TextView(this).apply {
            text = "Sua música. Seu universo."
            textSize = 16f
            setTextColor(Color.WHITE)
        }

        layout.addView(title)
        layout.addView(subtitle)

        setContentView(layout)
    }
}
