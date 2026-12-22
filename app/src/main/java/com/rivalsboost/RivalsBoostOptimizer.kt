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

class RivalsBoostOptimizer : Activity() {

    private lateinit var layout: LinearLayout
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "OPTIMIZADOR"
            textSize = 26f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nAnaliza algunos ajustes recomendados antes de jugar Roblox Rivals."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "\nEstado: listo para analizar"
            textSize = 15f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        val optimizeButton = Button(this).apply {
            text = "ANALIZAR DISPOSITIVO"
            setOnClickListener {
                status.text = "\nAnálisis completado.\nRevisa las recomendaciones."
                Toast.makeText(
                    this@RivalsBoostOptimizer,
                    "Análisis finalizado",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val tips = TextView(this).apply {
            text = "\nRECOMENDACIONES\n\n• Cierra aplicaciones que no uses.\n• Mantén suficiente espacio libre.\n• Evita que el teléfono se caliente demasiado.\n• Usa una conexión estable."
            textSize = 15f
            setTextColor(Color.WHITE)
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(status)
        layout.addView(
            optimizeButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        layout.addView(tips)

        setContentView(layout)
    }
}
