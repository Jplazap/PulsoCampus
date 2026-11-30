package com.example.noticias_vdrssemanal_revista.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noticias_vdrssemanal_revista.R
import com.example.noticias_vdrssemanal_revista.data.SampleDataProvider
import com.example.noticias_vdrssemanal_revista.repository.NoticiaRepository
import kotlinx.coroutines.launch

class NoticiasActivity : AppCompatActivity() {

    private lateinit var contenedorNoticiaDestacada: FrameLayout
    private lateinit var contenedorNoticias: LinearLayout
    private lateinit var progressNoticias: ProgressBar
    private lateinit var txtErrorNoticias: TextView
    private var txtSubtituloNoticias: TextView? = null

    private val repository = NoticiaRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_noticias)

        contenedorNoticiaDestacada = findViewById(R.id.contenedorNoticiaDestacada)
        contenedorNoticias = findViewById(R.id.contenedorNoticias)
        progressNoticias = findViewById(R.id.progressNoticias)
        txtErrorNoticias = findViewById(R.id.txtErrorNoticias)
        txtSubtituloNoticias = findViewById(R.id.txtSubtituloNoticias)

        val btnRegresar = findViewById<Button>(R.id.btnRegresarNoticias)
        btnRegresar.setOnClickListener { finish() }

        NavigationHelper.setupBottomNavigation(this, NavigationHelper.Tab.NOTICIAS)
        cargarNoticias()
    }

    private fun cargarNoticias() {
        progressNoticias.visibility = View.VISIBLE
        txtErrorNoticias.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val noticias = repository.obtenerNoticias()

                if (noticias.isEmpty()) {
                    mostrarError(getString(R.string.state_empty_noticias))
                } else {
                    EditorialBinder.bindNoticias(
                        this@NoticiasActivity,
                        contenedorNoticiaDestacada,
                        contenedorNoticias,
                        noticias,
                        txtSubtituloNoticias
                    )
                }
            } catch (_: Exception) {
                // Intentar con datos de ejemplo ante fallo
                try {
                    val muestras = SampleDataProvider.obtenerNoticiasEjemplo()
                    EditorialBinder.bindNoticias(
                        this@NoticiasActivity,
                        contenedorNoticiaDestacada,
                        contenedorNoticias,
                        muestras,
                        txtSubtituloNoticias
                    )
                } catch (_: Exception) {
                    mostrarError(getString(R.string.state_error))
                }
            } finally {
                progressNoticias.visibility = View.GONE
            }
        }
    }

    private fun mostrarError(mensaje: String) {
        txtErrorNoticias.text = mensaje
        txtErrorNoticias.visibility = View.VISIBLE
    }
}
