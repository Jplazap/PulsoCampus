package com.example.noticias_vdrssemanal_revista.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class VideoYoutube(
    val id: Long,
    val titulo: String,

    @SerialName("imagen_url")
    val imagenUrl: String? = null,

    @SerialName("fecha_publicacion")
    val fechaPublicacion: String? = null,

    val enlace: String,
    val orden: Int,

    @SerialName("created_at")
    val createdAt: String? = null
)