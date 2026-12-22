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

class RivalsBoostAdvanced : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "HERRAMIENTAS AVANZADAS"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nHerramientas de diagnóstico y mantenimiento de RIVALSBOOST."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        addTool(layout, "Verificar aplicación")
        addTool(layout, "Consultar información")
        addTool(layout, "Revisar preferencias")

        val warning = TextView(this).apply {
            text = "\nEstas herramientas no modifican archivos internos de Roblox ni fuerzan cambios del sistema."
            textSize = 13f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(warning)
        setContentView(layout)
    }

    private fun addTool(layout: LinearLayout, name: String) {
        val button = Button(this).apply {
            text = name

            setOnClickListener {
                val message = when (name) {
                    "Verificar aplicación" ->
                        "RIVALSBOOST está ejecutándose correctamente."

                    "Consultar información" ->
                        "Versión: 1.0\nMódulo: herramientas avanzadas"

                    else -> {
                        val preferences =
                            getSharedPreferences("RivalsBoost", MODE_PRIVATE)

                        "Preferencias guardadas: ${preferences.all.size}"
                    }
                }

                Toast.makeText(
                    this@RivalsBoostAdvanced,
                    message,
                    Toast.LENGTH_LONG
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
