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
import android.content.DialogInterface
import androidx.appcompat.app.AlertDialog

class RivalsBoostRestore : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "RESTAURAR CONFIGURACIÓN"
            textSize = 24f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nRestaura las preferencias guardadas por RIVALSBOOST."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val warning = TextView(this).apply {
            text = "\nEsto solo borrará las preferencias de RIVALSBOOST. No elimina Roblox ni tus archivos personales."
            textSize = 14f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        val restoreButton = Button(this).apply {
            text = "RESTAURAR AHORA"

            setOnClickListener {
                showConfirmation()
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(warning)

        layout.addView(
            restoreButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        setContentView(layout)
    }

    private fun showConfirmation() {
        android.app.AlertDialog.Builder(this)
            .setTitle("¿Restaurar preferencias?")
            .setMessage(
                "Se borrarán los ajustes guardados por RIVALSBOOST. ¿Deseas continuar?"
            )
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Restaurar") { _, _ ->
                getSharedPreferences("RivalsBoost", MODE_PRIVATE)
                    .edit()
                    .clear()
                    .apply()

                Toast.makeText(
                    this,
                    "Preferencias restauradas",
                    Toast.LENGTH_SHORT
                ).show()
            }
            .show()
    }
}
