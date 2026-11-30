package com.example.noticias_vdrssemanal_revista.ui

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.net.toUri
import com.bumptech.glide.Glide
import com.example.noticias_vdrssemanal_revista.R
import com.example.noticias_vdrssemanal_revista.model.Noticia
import com.example.noticias_vdrssemanal_revista.model.Revista
import com.example.noticias_vdrssemanal_revista.model.VideoYoutube
import com.google.android.material.button.MaterialButton

object EditorialBinder {

    fun bindNoticias(
        context: Context,
        featuredContainer: ViewGroup,
        rowsContainer: ViewGroup,
        noticias: List<Noticia>,
        subtitleView: View? = null
    ) {
        featuredContainer.removeAllViews()
        rowsContainer.removeAllViews()

        if (noticias.isEmpty()) {
            subtitleView?.visibility = View.GONE
            return
        }

        val inflater = LayoutInflater.from(context)

        // Primera noticia como noticia destacada
        val destacada = noticias.first()
        val featureView = inflater.inflate(R.layout.item_editorial_feature, featuredContainer, false)
        val imgFeature = featureView.findViewById<ImageView>(R.id.imgFeatureNoticia)
        val txtCatFeature = featureView.findViewById<TextView>(R.id.txtFeatureCategoria)
        val txtFechaFeature = featureView.findViewById<TextView>(R.id.txtFeatureFecha)
        val txtTitularFeature = featureView.findViewById<TextView>(R.id.txtFeatureTitular)
        val btnFeatureLeer = featureView.findViewById<MaterialButton>(R.id.btnFeatureLeer)

        txtCatFeature.text = destacada.categoria.uppercase()
        txtFechaFeature.text = destacada.fechaPublicacion
        txtTitularFeature.text = destacada.titular

        Glide.with(context)
            .load(destacada.imagenUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_report_image)
            .into(imgFeature)

        featureView.setOnClickListener { abrirEnlace(context, destacada.enlace) }
        btnFeatureLeer.setOnClickListener { abrirEnlace(context, destacada.enlace) }
        featuredContainer.addView(featureView)

        // Resto de noticias en lista compacta
        val restantes = noticias.drop(1)
        if (restantes.isEmpty()) {
            subtitleView?.visibility = View.GONE
        } else {
            subtitleView?.visibility = View.VISIBLE
            restantes.forEach { noticia ->
                val rowView = inflater.inflate(R.layout.item_editorial_row, rowsContainer, false)
                val imgRow = rowView.findViewById<ImageView>(R.id.imgRowNoticia)
                val txtCatRow = rowView.findViewById<TextView>(R.id.txtRowCategoria)
                val txtFechaRow = rowView.findViewById<TextView>(R.id.txtRowFecha)
                val txtTitularRow = rowView.findViewById<TextView>(R.id.txtRowTitular)

                txtCatRow.text = noticia.categoria.uppercase()
                txtFechaRow.text = noticia.fechaPublicacion
                txtTitularRow.text = noticia.titular

                Glide.with(context)
                    .load(noticia.imagenUrl)
                    .placeholder(android.R.drawable.ic_menu_gallery)
                    .error(android.R.drawable.ic_menu_report_image)
                    .into(imgRow)

                rowView.setOnClickListener { abrirEnlace(context, noticia.enlace) }
                rowsContainer.addView(rowView)
            }
        }
    }

    fun bindRevistas(
        context: Context,
        container: ViewGroup,
        revistas: List<Revista>
    ) {
        container.removeAllViews()
        val inflater = LayoutInflater.from(context)

        revistas.forEach { revista ->
            val cardView = inflater.inflate(R.layout.item_revista_card, container, false)
            val imgPortada = cardView.findViewById<ImageView>(R.id.imgPortadaRevista)
            val txtTitulo = cardView.findViewById<TextView>(R.id.txtTituloRevista)
            val txtFecha = cardView.findViewById<TextView>(R.id.txtFechaRevista)
            val btnLeer = cardView.findViewById<MaterialButton>(R.id.btnLeerRevista)

            txtTitulo.text = revista.titulo
            val mesTexto = revista.nombreMes?.takeIf { it.isNotBlank() }
                ?: revista.mes?.let { "Mes $it" }
                ?: ""
            txtFecha.text = listOf(mesTexto, revista.anio.toString())
                .filter { it.isNotBlank() }
                .joinToString(" • ")

            Glide.with(context)
                .load(revista.imagenUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(imgPortada)

            cardView.setOnClickListener { abrirEnlace(context, revista.enlace) }
            btnLeer.setOnClickListener { abrirEnlace(context, revista.enlace) }
            container.addView(cardView)
        }
    }

    fun bindVideos(
        context: Context,
        container: ViewGroup,
        videos: List<VideoYoutube>
    ) {
        container.removeAllViews()
        val inflater = LayoutInflater.from(context)

        videos.forEach { video ->
            val cardView = inflater.inflate(R.layout.item_video_card, container, false)
            val imgMiniatura = cardView.findViewById<ImageView>(R.id.imgMiniaturaVideo)
            val txtFecha = cardView.findViewById<TextView>(R.id.txtFechaVideo)
            val txtTitulo = cardView.findViewById<TextView>(R.id.txtTituloVideo)
            val btnVer = cardView.findViewById<MaterialButton>(R.id.btnVerVideo)

            txtTitulo.text = video.titulo
            val fechaStr = video.fechaPublicacion?.takeIf { it.isNotBlank() }
            if (fechaStr != null) {
                txtFecha.visibility = View.VISIBLE
                txtFecha.text = fechaStr
            } else {
                txtFecha.visibility = View.GONE
            }

            Glide.with(context)
                .load(video.imagenUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.ic_menu_report_image)
                .into(imgMiniatura)

            cardView.setOnClickListener { abrirEnlace(context, video.enlace) }
            btnVer.setOnClickListener { abrirEnlace(context, video.enlace) }
            container.addView(cardView)
        }
    }

    fun abrirEnlace(context: Context, enlace: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, enlace.toUri())
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(
                context,
                "No se pudo abrir el enlace.",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
