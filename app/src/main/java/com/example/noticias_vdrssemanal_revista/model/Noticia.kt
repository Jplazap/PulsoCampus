package com.example.noticias_vdrssemanal_revista.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Noticia(
    val id: Long,
    val categoria: String,
    val titular: String,

    @SerialName("imagen_url")
    val imagenUrl: String,

    @SerialName("fecha_publicacion")
    val fechaPublicacion: String,

    val enlace: String,

    @SerialName("created_at")
    val createdAt: String? = null
)
