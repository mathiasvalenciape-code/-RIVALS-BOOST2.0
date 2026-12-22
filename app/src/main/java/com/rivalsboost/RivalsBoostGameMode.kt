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

class RivalsBoostGameMode : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "MODO DE JUEGO"
            textSize = 26f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nSelecciona un perfil para preparar tu dispositivo antes de jugar."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        addMode(layout, "MODO EQUILIBRADO")
        addMode(layout, "MODO RENDIMIENTO")
        addMode(layout, "MODO AHORRO")

        val note = TextView(this).apply {
            text = "\nLos perfiles guardan preferencias. No modifican directamente Roblox ni garantizan más FPS."
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(note)
        setContentView(layout)
    }

    private fun addMode(layout: LinearLayout, mode: String) {
        val button = Button(this).apply {
            text = mode

            setOnClickListener {
                getSharedPreferences("RivalsBoost", MODE_PRIVATE)
                    .edit()
                    .putString("game_mode", mode)
                    .apply()

                Toast.makeText(
                    this@RivalsBoostGameMode,
                    "$mode seleccionado",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 12, 0, 0)
            }
        )
    }
}
