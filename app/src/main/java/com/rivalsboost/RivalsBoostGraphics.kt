
package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostGraphics : Activity() {

    private lateinit var status: TextView
    private lateinit var preferences: android.content.SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        preferences = getSharedPreferences(
            "RivalsBoostGraphics",
            MODE_PRIVATE
        )

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(10, 15, 29))
        }

        val title = TextView(this).apply {
            text = "CONFIGURACIÓN GRÁFICA"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "Selecciona un perfil gráfico."
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 25, 0, 25)
        }

        layout.addView(title)
        layout.addView(status)

        addProfile(layout, "EQUILIBRADO", "balanced")
        addProfile(layout, "RENDIMIENTO", "performance")
        addProfile(layout, "CALIDAD", "quality")

        val back = Button(this).apply {
            text = "VOLVER"
            setOnClickListener { finish() }
        }

        layout.addView(back)

        val saved = preferences.getString("profile", null)
        if (saved != null) {
            status.text = "Perfil guardado: $saved"
        }

        setContentView(layout)
    }

    private fun addProfile(
        layout: LinearLayout,
        label: String,
        value: String
    ) {
        val button = Button(this).apply {
            text = label

            setOnClickListener {
                preferences.edit()
                    .putString("profile", value)
                    .apply()

                status.text = "Perfil seleccionado: $label"
            }
        }

        layout.addView(button)
    }
}
