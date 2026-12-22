package com.rivalsboost

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.content.Intent

class RivalsBoostIntegration : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 30, 25, 30)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "RIVALSBOOST INTEGRATION"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nCENTRO DE MÓDULOS\nSelecciona una herramienta para abrirla."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        addModule(layout, "Verificación Roblox", RivalsBoostVerification::class.java)
        addModule(layout, "Rendimiento", RivalsBoostPerformance::class.java)
        addModule(layout, "Gráficos", RivalsBoostGraphics::class.java)
        addModule(layout, "Pantalla", RivalsBoostDisplay::class.java)
        addModule(layout, "Optimizador", RivalsBoostOptimizer::class.java)
        addModule(layout, "Memoria RAM", RivalsBoostMemory::class.java)
        addModule(layout, "Modo de juego", RivalsBoostGameMode::class.java)
        addModule(layout, "Configuración", RivalsBoostSettings::class.java)
        addModule(layout, "Herramientas avanzadas", RivalsBoostAdvanced::class.java)
        addModule(layout, "Performance Plus", RivalsBoostPerformancePlus::class.java)
        addModule(layout, "Permisos Android", RivalsBoostAndroidPermissions::class.java)
        addModule(layout, "Shizuku", RivalsBoostShizuku::class.java)
        addModule(layout, "Restaurar", RivalsBoostRestore::class.java)

        setContentView(layout)
    }

    private fun addModule(
        layout: LinearLayout,
        label: String,
        activityClass: Class<out Activity>
    ) {
        val button = Button(this).apply {
            text = label
            setOnClickListener {
                startActivity(Intent(this@RivalsBoostIntegration, activityClass))
            }
        }

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 7, 0, 0)
            }
        )
    }
}
