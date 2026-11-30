
package com.example.noticias_vdrssemanal_revista.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Revista(
    val id: Long,
    val titulo: String,

    @SerialName("imagen_url")
    val imagenUrl: String,

    val anio: Int,
    val mes: Int? = null,

    @SerialName("nombre_mes")
    val nombreMes: String? = null,

    val enlace: String,

    @SerialName("created_at")
    val createdAt: String? = null
)
