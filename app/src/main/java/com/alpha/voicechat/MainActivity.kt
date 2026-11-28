
package com.alpha.voicechat

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
            setBackgroundColor(Color.rgb(12, 12, 16))
        }

        val title = TextView(this).apply {
            text = "ALPHA"
            textSize = 36f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
        }

        val subtitle = TextView(this).apply {
            text = "VOICE CHAT"
            textSize = 20f
            gravity = Gravity.CENTER
            setTextColor(Color.rgb(220, 35, 45))
        }

        val welcome = TextView(this).apply {
            text = "Welcome to ALPHA Voice Chat"
            textSize = 16f
            gravity = Gravity.CENTER
            setTextColor(Color.LTGRAY)
            setPadding(0, 30, 0, 0)
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(welcome)

        setContentView(layout)
    }
}
