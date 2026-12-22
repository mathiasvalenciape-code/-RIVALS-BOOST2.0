package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostAppIdentity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 40, 30, 40)
            setBackgroundColor(Color.rgb(8, 14, 30))
        }

        val logo = TextView(this).apply {
            text = "◆"
            textSize = 85f
            setTextColor(Color.rgb(0, 180, 255))
            gravity = Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "RIVALS"
            textSize = 36f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "BOOST"
            textSize = 23f
            setTextColor(Color.rgb(0, 180, 255))
            gravity = Gravity.CENTER
            letterSpacing = 0.3f
        }

        val version = TextView(this).apply {
            text = "\nANDROID OPTIMIZER\nVERSION 1.0"
            textSize = 13f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(logo)
        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(version)

        setContentView(layout)
    }
}
