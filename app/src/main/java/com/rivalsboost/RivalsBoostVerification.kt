
package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostVerification : Activity() {

    private val robloxPackage = "com.roblox.client"

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 30, 25, 30)
            setBackgroundColor(Color.rgb(10, 15, 29))
        }

        val title = TextView(this).apply {
            text = "VERIFICAR ROBLOX"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 25)
        }

        status = TextView(this).apply {
            text = "Pulsa el botón para comprobar Roblox."
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 15, 0, 25)
        }

        val verifyButton = Button(this).apply {
            text = "VERIFICAR INSTALACIÓN"
            setOnClickListener {
                verifyRoblox()
            }
        }

        val openButton = Button(this).apply {
            text = "ABRIR ROBLOX"
            setOnClickListener {
                openRoblox()
            }
        }

        val backButton = Button(this).apply {
            text = "VOLVER AL MENÚ"
            setOnClickListener {
                finish()
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(verifyButton)
        layout.addView(openButton)
        layout.addView(backButton)

        setContentView(layout)
    }

    private fun verifyRoblox() {
        val launchIntent =
            packageManager.getLaunchIntentForPackage(robloxPackage)

        if (launchIntent != null) {
            status.text = "ROBLOX DETECTADO\nEstá instalado."
        } else {
            status.text = "ROBLOX NO DETECTADO\nComprueba su instalación."
        }
    }

    private fun openRoblox() {
        val launchIntent =
            packageManager.getLaunchIntentForPackage(robloxPackage)

        if (launchIntent != null) {
            startActivity(launchIntent)
        } else {
            status.text = "No se puede abrir Roblox porque no se detectó."
        }
    }
}
