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
import com.example.noticias_vdrssemanal_revista.repository.VideoYoutubeRepository
import kotlinx.coroutines.launch

class ResumenActivity : AppCompatActivity() {

    private lateinit var contenedorResumen: LinearLayout
    private lateinit var progressResumen: ProgressBar
    private lateinit var txtErrorResumen: TextView

    private val repository = VideoYoutubeRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumen)

        contenedorResumen = findViewById(R.id.contenedorResumen)
        progressResumen = findViewById(R.id.progressResumen)
        txtErrorResumen = findViewById(R.id.txtErrorResumen)

        val btnRegresar = findViewById<Button>(R.id.btnRegresarResumen)
        btnRegresar.setOnClickListener { finish() }

        NavigationHelper.setupBottomNavigation(this, NavigationHelper.Tab.VIDEOS)
        cargarVideos()
    }

    private fun cargarVideos() {
        progressResumen.visibility = View.VISIBLE
        txtErrorResumen.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val videos = repository.obtenerVideos()

                if (videos.isEmpty()) {
                    mostrarError(getString(R.string.state_empty_videos))
                } else {
                    EditorialBinder.bindVideos(
                        this@ResumenActivity,
                        contenedorResumen,
                        videos
                    )
                }
            } catch (_: Exception) {
                try {
                    val muestras = SampleDataProvider.obtenerVideosEjemplo()
                    EditorialBinder.bindVideos(
                        this@ResumenActivity,
                        contenedorResumen,
                        muestras
                    )
                } catch (_: Exception) {
                    mostrarError(getString(R.string.state_error))
                }
            } finally {
                progressResumen.visibility = View.GONE
            }
        }
    }

    private fun mostrarError(mensaje: String) {
        txtErrorResumen.text = mensaje
        txtErrorResumen.visibility = View.VISIBLE
    }
}
