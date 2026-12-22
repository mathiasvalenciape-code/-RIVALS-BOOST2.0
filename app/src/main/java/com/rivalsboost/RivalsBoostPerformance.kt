
package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostPerformance : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(10, 15, 29))
        }

        val title = TextView(this).apply {
            text = "RENDIMIENTO"
            textSize = 27f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "Selecciona una opción para revisar tu preparación."
            textSize = 15f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 25, 0, 25)
        }

        val options = listOf(
            "Preparar dispositivo" to {
                status.text =
                    "Cierra aplicaciones que no estés usando y revisa la conexión."
            },
            "Recomendaciones de FPS" to {
                status.text =
                    "Usa una conexión estable y evita procesos innecesarios."
            },
            "Consejos de temperatura" to {
                status.text =
                    "Evita jugar mientras el dispositivo está demasiado caliente."
            }
        )

        layout.addView(title)
        layout.addView(status)

        options.forEach { (label, action) ->
            val button = Button(this).apply {
                text = label
                setOnClickListener { action() }
            }
            layout.addView(button)
        }

        val back = Button(this).apply {
            text = "VOLVER"
            setOnClickListener { finish() }
        }

        layout.addView(back)
        setContentView(layout)
    }
}
