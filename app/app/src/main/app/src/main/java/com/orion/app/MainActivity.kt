package com.orion.app

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tela = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }
        listOf("ORION", "Lançamentos", "Categorias", "Séries antigas", "Biblioteca")
            .forEach { nome ->
                tela.addView(TextView(this).apply {
                    text = nome
                    textSize = 24f
                    setPadding(0, 24, 0, 24)
                })
            }
        setContentView(tela)
    }
}
