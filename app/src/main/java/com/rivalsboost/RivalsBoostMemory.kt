package com.rivalsboost

import android.app.Activity
import android.app.ActivityManager
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class RivalsBoostMemory : Activity() {

    private lateinit var memoryInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 35, 30, 35)
            setBackgroundColor(Color.rgb(12, 18, 35))
        }

        val title = TextView(this).apply {
            text = "MEMORIA DEL DISPOSITIVO"
            textSize = 23f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        memoryInfo = TextView(this).apply {
            text = "\nPulsa el botón para consultar la memoria RAM disponible."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "CONSULTAR MEMORIA"
            setOnClickListener {
                showMemory()
            }
        }

        layout.addView(title)
        layout.addView(memoryInfo)

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        setContentView(layout)
    }

    private fun showMemory() {
        val activityManager =
            getSystemService(ACTIVITY_SERVICE) as ActivityManager

        val info = ActivityManager.MemoryInfo()
        activityManager.getMemoryInfo(info)

        val available = info.availMem / (1024 * 1024)
        val total = info.totalMem / (1024 * 1024)

        memoryInfo.text =
            "\nRAM disponible: ${available} MB\n" +
            "RAM total: ${total} MB\n\n" +
            "Esta información corresponde al dispositivo Android."
    }
}
