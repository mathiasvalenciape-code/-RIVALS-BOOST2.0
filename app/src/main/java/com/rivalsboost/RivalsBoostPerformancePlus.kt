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

class RivalsBoostPerformancePlus : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "PERFORMANCE PLUS"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nHerramientas adicionales para preparar tu teléfono antes de jugar."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        addRecommendation(layout, "Cierra aplicaciones que no estés utilizando.")
        addRecommendation(layout, "Activa el modo de juego del teléfono si está disponible.")
        addRecommendation(layout, "Mantén una conexión Wi-Fi estable.")
        addRecommendation(layout, "Evita jugar mientras el teléfono está demasiado caliente.")
        addRecommendation(layout, "Comprueba que Roblox esté actualizado.")

        val button = Button(this).apply {
            text = "GUARDAR PERFIL PLUS"

            setOnClickListener {
                getSharedPreferences("RivalsBoost", MODE_PRIVATE)
                    .edit()
                    .putBoolean("performance_plus_enabled", true)
                    .apply()

                Toast.makeText(
                    this@RivalsBoostPerformancePlus,
                    "Perfil Plus guardado",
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
                setMargins(0, 20, 0, 0)
            }
        )

        setContentView(layout)
    }

    private fun addRecommendation(layout: LinearLayout, message: String) {
        val text = TextView(this).apply {
            text = "• $message"
            textSize = 15f
            setTextColor(Color.WHITE)
            setPadding(0, 12, 0, 12)
        }

        layout.addView(text)
    }
}
