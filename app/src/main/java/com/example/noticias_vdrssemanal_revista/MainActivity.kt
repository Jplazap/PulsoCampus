package com.example.noticias_vdrssemanal_revista

import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.noticias_vdrssemanal_revista.data.SampleDataProvider
import com.example.noticias_vdrssemanal_revista.repository.NoticiaRepository
import com.example.noticias_vdrssemanal_revista.repository.RevistaRepository
import com.example.noticias_vdrssemanal_revista.repository.VideoYoutubeRepository
import com.example.noticias_vdrssemanal_revista.ui.EditorialBinder
import com.example.noticias_vdrssemanal_revista.ui.NavigationHelper
import com.google.android.material.button.MaterialButton
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private val noticiaRepo = NoticiaRepository()
    private val revistaRepo = RevistaRepository()
    private val videoRepo = VideoYoutubeRepository()

    private var currentTab = NavigationHelper.Tab.NOTICIAS

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupNavigation()
        cargarSeccion(currentTab)
    }

    private fun setupNavigation() {
        NavigationHelper.setupBottomNavigation(this, currentTab) { tab ->
            if (tab != currentTab) {
                currentTab = tab
                NavigationHelper.setupBottomNavigation(this, currentTab) { t ->
                    if (t != currentTab) {
                        currentTab = t
                        NavigationHelper.setupBottomNavigation(this, currentTab, null)
                        cargarSeccion(currentTab)
                        actualizarHeader()
                    }
                }
                cargarSeccion(tab)
                actualizarHeader()
            }
        }
    }

    private fun actualizarHeader() {
        val txtSubtitle = findViewById<TextView>(R.id.txtHeaderSubtitle)
        val txtTitle = findViewById<TextView>(R.id.txtHeaderTitle)
        txtTitle?.text = getString(R.string.app_name)

        when (currentTab) {
            NavigationHelper.Tab.NOTICIAS ->
                txtSubtitle?.text = getString(R.string.section_noticias_desc)
            NavigationHelper.Tab.REVISTAS ->
                txtSubtitle?.text = getString(R.string.section_revistas_desc)
            NavigationHelper.Tab.VIDEOS ->
                txtSubtitle?.text = getString(R.string.section_videos_desc)
        }
    }

    private fun cargarSeccion(tab: NavigationHelper.Tab) {
        val seccionNoticias = findViewById<LinearLayout>(R.id.seccionNoticias)
        val seccionRevistas = findViewById<LinearLayout>(R.id.seccionRevistas)
        val seccionVideos = findViewById<LinearLayout>(R.id.seccionVideos)
        val layoutCargando = findViewById<LinearLayout>(R.id.layoutCargando)
        val layoutError = findViewById<LinearLayout>(R.id.layoutError)
        val layoutVacio = findViewById<LinearLayout>(R.id.layoutVacio)

        // Ocultar todo
        seccionNoticias?.visibility = View.GONE
        seccionRevistas?.visibility = View.GONE
        seccionVideos?.visibility = View.GONE
        layoutError?.visibility = View.GONE
        layoutVacio?.visibility = View.GONE

        // Mostrar cargando
        layoutCargando?.visibility = View.VISIBLE

        when (tab) {
            NavigationHelper.Tab.NOTICIAS -> cargarNoticias()
            NavigationHelper.Tab.REVISTAS -> cargarRevistas()
            NavigationHelper.Tab.VIDEOS -> cargarVideos()
        }
    }

    private fun cargarNoticias() {
        lifecycleScope.launch {
            try {
                val noticias = noticiaRepo.obtenerNoticias()
                ocultarCargando()

                if (noticias.isEmpty()) {
                    mostrarVacio(getString(R.string.state_empty_noticias))
                } else {
                    mostrarSeccionNoticias()
                    val featured = findViewById<FrameLayout>(R.id.contenedorNoticiaDestacada)
                    val rows = findViewById<LinearLayout>(R.id.contenedorNoticias)
                    val subtitle = findViewById<TextView>(R.id.txtTituloOtrasNoticias)
                    EditorialBinder.bindNoticias(this@MainActivity, featured, rows, noticias, subtitle)
                }
            } catch (_: Exception) {
                ocultarCargando()
                mostrarError {
                    cargarSeccion(NavigationHelper.Tab.NOTICIAS)
                }
                configurarMuestra {
                    ocultarError()
                    mostrarSeccionNoticias()
                    val noticias = SampleDataProvider.obtenerNoticiasEjemplo()
                    val featured = findViewById<FrameLayout>(R.id.contenedorNoticiaDestacada)
                    val rows = findViewById<LinearLayout>(R.id.contenedorNoticias)
                    val subtitle = findViewById<TextView>(R.id.txtTituloOtrasNoticias)
                    EditorialBinder.bindNoticias(this@MainActivity, featured, rows, noticias, subtitle)
                }
            }
        }
    }

    private fun cargarRevistas() {
        lifecycleScope.launch {
            try {
                val revistas = revistaRepo.obtenerRevistas()
                ocultarCargando()

                if (revistas.isEmpty()) {
                    mostrarVacio(getString(R.string.state_empty_revistas))
                } else {
                    mostrarSeccionRevistas()
                    val container = findViewById<LinearLayout>(R.id.contenedorRevistas)
                    EditorialBinder.bindRevistas(this@MainActivity, container, revistas)
                }
            } catch (_: Exception) {
                ocultarCargando()
                mostrarError {
                    cargarSeccion(NavigationHelper.Tab.REVISTAS)
                }
                configurarMuestra {
                    ocultarError()
                    mostrarSeccionRevistas()
                    val revistas = SampleDataProvider.obtenerRevistasEjemplo()
                    val container = findViewById<LinearLayout>(R.id.contenedorRevistas)
                    EditorialBinder.bindRevistas(this@MainActivity, container, revistas)
                }
            }
        }
    }

    private fun cargarVideos() {
        lifecycleScope.launch {
            try {
                val videos = videoRepo.obtenerVideos()
                ocultarCargando()

                if (videos.isEmpty()) {
                    mostrarVacio(getString(R.string.state_empty_videos))
                } else {
                    mostrarSeccionVideos()
                    val container = findViewById<LinearLayout>(R.id.contenedorResumen)
                    EditorialBinder.bindVideos(this@MainActivity, container, videos)
                }
            } catch (_: Exception) {
                ocultarCargando()
                mostrarError {
                    cargarSeccion(NavigationHelper.Tab.VIDEOS)
                }
                configurarMuestra {
                    ocultarError()
                    mostrarSeccionVideos()
                    val videos = SampleDataProvider.obtenerVideosEjemplo()
                    val container = findViewById<LinearLayout>(R.id.contenedorResumen)
                    EditorialBinder.bindVideos(this@MainActivity, container, videos)
                }
            }
        }
    }

    // Helpers de visibilidad

    private fun ocultarCargando() {
        findViewById<LinearLayout>(R.id.layoutCargando)?.visibility = View.GONE
    }

    private fun mostrarSeccionNoticias() {
        findViewById<LinearLayout>(R.id.seccionNoticias)?.visibility = View.VISIBLE
    }

    private fun mostrarSeccionRevistas() {
        findViewById<LinearLayout>(R.id.seccionRevistas)?.visibility = View.VISIBLE
    }

    private fun mostrarSeccionVideos() {
        findViewById<LinearLayout>(R.id.seccionVideos)?.visibility = View.VISIBLE
    }

    private fun mostrarVacio(mensaje: String) {
        val layoutVacio = findViewById<LinearLayout>(R.id.layoutVacio)
        val txtVacio = findViewById<TextView>(R.id.txtVacioMensaje)
        txtVacio?.text = mensaje
        layoutVacio?.visibility = View.VISIBLE
    }

    private fun mostrarError(onRetry: () -> Unit) {
        val layoutError = findViewById<LinearLayout>(R.id.layoutError)
        val btnReintentar = findViewById<MaterialButton>(R.id.btnReintentar)
        layoutError?.visibility = View.VISIBLE
        btnReintentar?.setOnClickListener { onRetry() }
    }

    private fun configurarMuestra(onUseSample: () -> Unit) {
        val btnUsarMuestra = findViewById<MaterialButton>(R.id.btnUsarMuestra)
        btnUsarMuestra?.setOnClickListener { onUseSample() }
    }

    private fun ocultarError() {
        findViewById<LinearLayout>(R.id.layoutError)?.visibility = View.GONE
    }
}
