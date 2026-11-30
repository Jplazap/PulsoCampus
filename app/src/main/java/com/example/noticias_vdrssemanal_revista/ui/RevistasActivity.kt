package com.example.noticias_vdrssemanal_revista.ui

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noticias_vdrssemanal_revista.R
import com.example.noticias_vdrssemanal_revista.data.SampleDataProvider
import com.example.noticias_vdrssemanal_revista.repository.RevistaRepository
import kotlinx.coroutines.launch

class RevistasActivity : AppCompatActivity() {

    private lateinit var contenedorRevistas: LinearLayout
    private lateinit var progressRevistas: ProgressBar
    private lateinit var txtErrorRevistas: TextView

    private val repository = RevistaRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_revistas)

        contenedorRevistas = findViewById(R.id.contenedorRevistas)
        progressRevistas = findViewById(R.id.progressRevistas)
        txtErrorRevistas = findViewById(R.id.txtErrorRevistas)

        val btnRegresar = findViewById<Button>(R.id.btnRegresarRevistas)
        btnRegresar.setOnClickListener { finish() }

        NavigationHelper.setupBottomNavigation(this, NavigationHelper.Tab.REVISTAS)
        cargarRevistas()
    }

    private fun cargarRevistas() {
        progressRevistas.visibility = View.VISIBLE
        txtErrorRevistas.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val revistas = repository.obtenerRevistas()

                if (revistas.isEmpty()) {
                    mostrarError(getString(R.string.state_empty_revistas))
                } else {
                    EditorialBinder.bindRevistas(
                        this@RevistasActivity,
                        contenedorRevistas,
                        revistas
                    )
                }
            } catch (_: Exception) {
                try {
                    val muestras = SampleDataProvider.obtenerRevistasEjemplo()
                    EditorialBinder.bindRevistas(
                        this@RevistasActivity,
                        contenedorRevistas,
                        muestras
                    )
                } catch (_: Exception) {
                    mostrarError(getString(R.string.state_error))
                }
            } finally {
                progressRevistas.visibility = View.GONE
            }
        }
    }

    private fun mostrarError(mensaje: String) {
        txtErrorRevistas.text = mensaje
        txtErrorRevistas.visibility = View.VISIBLE
    }
}
