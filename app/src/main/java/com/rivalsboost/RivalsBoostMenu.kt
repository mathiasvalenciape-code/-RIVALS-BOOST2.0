
package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class RivalsBoostMenu : Activity() {

    private val dark = Color.rgb(10, 15, 29)
    private val blue = Color.rgb(35, 125, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(dark)
            setPadding(22, 28, 22, 28)
        }

        val title = TextView(this).apply {
            text = "RIVALSBOOST"
            textSize = 29f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Centro de optimización para Roblox Rivals"
            textSize = 14f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 8, 0, 24)
        }

        root.addView(title)
        root.addView(description)

        val scroll = ScrollView(this)
        val menu = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val options = listOf(
            "Verificar Roblox" to RivalsBoostVerification::class.java,
            "Rendimiento" to RivalsBoostPerformance::class.java,
            "Gráficos" to RivalsBoostGraphics::class.java,
            "Pantalla" to RivalsBoostDisplay::class.java,
            "Optimizador" to RivalsBoostOptimizer::class.java,
            "Memoria" to RivalsBoostMemory::class.java,
            "Modo de juego" to RivalsBoostGameMode::class.java,
            "Configuración" to RivalsBoostSettings::class.java,
            "Funciones avanzadas" to RivalsBoostAdvanced::class.java
        )

        for ((label, destination) in options) {
            val button = Button(this).apply {
                text = label
                textSize = 15f
                setTextColor(Color.WHITE)
                setBackgroundColor(blue)
                setOnClickListener {
                    startActivity(
                        android.content.Intent(
                            this@RivalsBoostMenu,
                            destination
                        )
                    )
                }
            }

            menu.addView(
                button,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    bottomMargin = 10
                }
            )
        }

        scroll.addView(menu)
        root.addView(
            scroll,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(root)
    }
}
