package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private val backgroundColor = Color.rgb(10, 15, 29)
    private val blueColor = Color.rgb(35, 125, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 35, 28, 35)
            setBackgroundColor(backgroundColor)
        }

        val title = TextView(this).apply {
            text = "RIVALSBOOST"
            textSize = 32f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setTypeface(null, android.graphics.Typeface.BOLD)
        }

        val subtitle = TextView(this).apply {
            text = "ROBLOX PERFORMANCE CENTER"
            textSize = 12f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Tu centro de configuración"
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 35, 0, 25)
        }

        val startButton = Button(this).apply {
            text = "ABRIR OPTIMIZADOR"
            setTextColor(Color.WHITE)
            setBackgroundColor(blueColor)
            setOnClickListener {
                status.text = "RIVALSBOOST está preparado."
            }
        }

        val verifyButton = Button(this).apply {
            text = "VERIFICAR ROBLOX"
            setOnClickListener {
                val installed = packageManager
                    .getLaunchIntentForPackage("com.roblox.client") != null

                status.text = if (installed) {
                    "Roblox está instalado."
                } else {
                    "No se detectó Roblox."
                }
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)

        layout.addView(startButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        layout.addView(verifyButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        setContentView(layout)
    }
}

