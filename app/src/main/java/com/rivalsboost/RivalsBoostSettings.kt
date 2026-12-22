package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class RivalsBoostSettings : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "AJUSTES DE RIVALSBOOST"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nPersonaliza las preferencias de la aplicación."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        addSetting(layout, "Notificaciones activadas", "notifications", true)
        addSetting(layout, "Animaciones activadas", "animations", true)
        addSetting(layout, "Sonidos activados", "sounds", false)

        val resetButton = Button(this).apply {
            text = "RESTABLECER PREFERENCIAS"

            setOnClickListener {
                getSharedPreferences("RivalsBoost", MODE_PRIVATE)
                    .edit()
                    .clear()
                    .apply()

                Toast.makeText(
                    this@RivalsBoostSettings,
                    "Preferencias restablecidas",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(
            resetButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 20, 0, 0)
            }
        )

        setContentView(layout)
    }

    private fun addSetting(
        layout: LinearLayout,
        label: String,
        key: String,
        defaultValue: Boolean
    ) {
        val preferences =
            getSharedPreferences("RivalsBoost", MODE_PRIVATE)

        val button = Button(this).apply {
            text = "$label: ${preferences.getBoolean(key, defaultValue)}"

            setOnClickListener {
                val newValue = !preferences.getBoolean(key, defaultValue)

                preferences.edit()
                    .putBoolean(key, newValue)
                    .apply()

                text = "$label: $newValue"
            }
        }

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 10, 0, 0)
            }
        )
    }
}
