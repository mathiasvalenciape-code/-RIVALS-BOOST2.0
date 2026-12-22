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

class RivalsBoostDisplay : Activity() {

    private lateinit var layout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "CONFIGURACIÓN DE PANTALLA"
            textSize = 23f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nAjusta tus preferencias visuales para jugar Roblox Rivals."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        addOption("Perfil equilibrado")
        addOption("Perfil de rendimiento")
        addOption("Perfil de calidad")

        val note = TextView(this).apply {
            text = "\nEstas opciones son recomendaciones. No cambian directamente la resolución ni los Hz del teléfono."
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(note)
        setContentView(layout)
    }

    private fun addOption(name: String) {
        val button = Button(this).apply {
            text = name
            setOnClickListener {
                getSharedPreferences("RivalsBoost", MODE_PRIVATE)
                    .edit()
                    .putString("display_profile", name)
                    .apply()

                Toast.makeText(
                    this@RivalsBoostDisplay,
                    "Perfil guardado: $name",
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
