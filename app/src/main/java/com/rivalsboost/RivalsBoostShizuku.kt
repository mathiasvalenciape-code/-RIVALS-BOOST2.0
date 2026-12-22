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
import android.content.Intent
import android.content.pm.PackageManager

class RivalsBoostShizuku : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "INTEGRACIÓN SHIZUKU"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nConsulta si Shizuku está instalado en tu dispositivo."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "\nEstado: sin verificar"
            textSize = 15f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        val verifyButton = Button(this).apply {
            text = "VERIFICAR SHIZUKU"

            setOnClickListener {
                val installed = try {
                    packageManager.getPackageInfo(
                        "moe.shizuku.privileged.api",
                        0
                    )
                    true
                } catch (e: PackageManager.NameNotFoundException) {
                    false
                }

                if (installed) {
                    status.text = "\nShizuku está instalado."
                    Toast.makeText(
                        this@RivalsBoostShizuku,
                        "Instalación detectada. Aún falta configurar la conexión.",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    status.text = "\nShizuku no está instalado."
                    Toast.makeText(
                        this@RivalsBoostShizuku,
                        "No se encontró Shizuku.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        val openButton = Button(this).apply {
            text = "INTENTAR ABRIR SHIZUKU"

            setOnClickListener {
                val intent = packageManager.getLaunchIntentForPackage(
                    "moe.shizuku.privileged.api"
                )

                if (intent != null) {
                    startActivity(intent)
                } else {
                    Toast.makeText(
                        this@RivalsBoostShizuku,
                        "Shizuku no está disponible.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(description)
        layout.addView(status)
        layout.addView(verifyButton)
        layout.addView(openButton)

        setContentView(layout)
    }
}
