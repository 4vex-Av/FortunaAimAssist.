package com.fortuna.aimassist

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.TextView
import android.widget.LinearLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)
        layout.setBackgroundColor(Color.rgb(20, 20, 30))

        val title = TextView(this)
        title.text = "Fortuna AimAssist"
        title.textSize = 26f
        title.setTextColor(Color.WHITE)

        val subtitle = TextView(this)
        subtitle.text = "Welcome to Fortuna AimAssist"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)

        layout.addView(title)
        layout.addView(subtitle)

        setContentView(layout)
    }
}
