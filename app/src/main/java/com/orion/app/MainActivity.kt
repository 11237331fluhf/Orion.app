package com.orion.app
tela.addView(texto("ORION", 30f))

secao(tela, "Lançamentos", listOf("Nome 1", "Nome 2"), "#1E3A8A")
// outras seções aqui

setContentView(...)
import android.app.Activity
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private fun Int.dp() = (this * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tela = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16.dp(), 16.dp(), 16.dp(), 16.dp())
        }
        tela.addView(texto("ORION", 30f))

        secao(tela, "Lançamentos", listOf("Filme A", "Filme B", "Filme C", "Filme D"), "#1E3A8A")
        secao(tela, "Ação", listOf("Filme E", "Filme F", "Filme G", "Filme H"), "#7F1D1D")
        secao(tela, "Comédia", listOf("Filme I", "Filme J", "Filme K", "Filme L"), "#14532D")
        secao(tela, "Séries antigas", listOf("Série A", "Série B", "Série C", "Série D"), "#4C1D95")

        setContentView(ScrollView(this).apply {
            setBackgroundColor(Color.parseColor("#0B0B12"))
            addView(tela)
        })
    }

    private fun texto(valor: String, tamanho: Float) = TextView(this).apply {
        text = valor
        textSize = tamanho
        setTextColor(Color.WHITE)
        setPadding(0, 16.dp(), 0, 8.dp())
    }

    private fun secao(tela: LinearLayout, nome: String, titulos: List<String>, cor: String) {
        tela.addView(texto(nome, 20f))
        val fileira = LinearLayout(this)
        titulos.forEach { titulo ->
            val capa = TextView(this).apply {
                text = titulo
                setTextColor(Color.WHITE)
                gravity = Gravity.CENTER
                background = GradientDrawable().apply {
                    setColor(Color.parseColor(cor))
                    cornerRadius = 12.dp().toFloat()
                }
                setOnClickListener {
                    Toast.makeText(context, titulo, Toast.LENGTH_SHORT).show()
                }
            }
            val medida = LinearLayout.LayoutParams(110.dp(), 160.dp())
            medida.rightMargin = 10.dp()
            fileira.addView(capa, medida)
        }
        tela.addView(HorizontalScrollView(this).apply { addView(fileira) })
    }
}
