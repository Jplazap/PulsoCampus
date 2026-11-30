package com.example.noticias_vdrssemanal_revista.data

import com.example.noticias_vdrssemanal_revista.model.Noticia
import com.example.noticias_vdrssemanal_revista.model.Revista
import com.example.noticias_vdrssemanal_revista.model.VideoYoutube

/**
 * Proveedor de contenido institucional precargado para garantizar
 * que la interfaz de Pulso Campus presente siempre datos estructurados
 * y completos, tanto en modo offline como ante fallos de conexión.
 */
object SampleDataProvider {

    fun obtenerNoticiasEjemplo(): List<Noticia> {
        return listOf(
            Noticia(
                id = 101L,
                categoria = "Investigación",
                titular = "UTEQ presenta avances pioneros en proyectos de sostenibilidad agrícola e inteligencia aplicada",
                imagenUrl = "https://images.unsplash.com/photo-1523240795612-9a054b0db644?w=800&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-28",
                enlace = "https://www.uteq.edu.ec"
            ),
            Noticia(
                id = 102L,
                categoria = "Académico",
                titular = "Convocatoria abierta para el programa de movilidad académica internacional y becas de posgrado",
                imagenUrl = "https://images.unsplash.com/photo-1524178232363-1fb2b075b655?w=500&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-25",
                enlace = "https://www.uteq.edu.ec"
            ),
            Noticia(
                id = 103L,
                categoria = "Campus",
                titular = "Inauguración de los nuevos laboratorios de computación de alto rendimiento y robótica",
                imagenUrl = "https://images.unsplash.com/photo-1581092918056-0c4c3acd3789?w=500&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-22",
                enlace = "https://www.uteq.edu.ec"
            ),
            Noticia(
                id = 104L,
                categoria = "Comunidad",
                titular = "Estudiantes de ingeniería destacan en el certamen nacional de innovación tecnológica",
                imagenUrl = "https://images.unsplash.com/photo-1531482615713-2afd69097998?w=500&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-19",
                enlace = "https://www.uteq.edu.ec"
            )
        )
    }

    fun obtenerRevistasEjemplo(): List<Revista> {
        return listOf(
            Revista(
                id = 201L,
                titulo = "Revista Ciencia y Tecnología - Volumen 16, Edición Especial",
                imagenUrl = "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?w=600&auto=format&fit=crop&q=80",
                anio = 2026,
                mes = 11,
                nombreMes = "Noviembre",
                enlace = "https://revistas.uteq.edu.ec"
            ),
            Revista(
                id = 202L,
                titulo = "Revista de Ciencias Agropecuarias y Ambientales",
                imagenUrl = "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=600&auto=format&fit=crop&q=80",
                anio = 2026,
                mes = 9,
                nombreMes = "Septiembre",
                enlace = "https://revistas.uteq.edu.ec"
            ),
            Revista(
                id = 203L,
                titulo = "Innovación Educativa y Transformación Digital Superior",
                imagenUrl = "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=600&auto=format&fit=crop&q=80",
                anio = 2026,
                mes = 6,
                nombreMes = "Junio",
                enlace = "https://revistas.uteq.edu.ec"
            )
        )
    }

    fun obtenerVideosEjemplo(): List<VideoYoutube> {
        return listOf(
            VideoYoutube(
                id = 301L,
                titulo = "Resumen Semanal: Feria de Ciencia, Innovación y Emprendimiento UTEQ 2026",
                imagenUrl = "https://images.unsplash.com/photo-1492619375914-88005aa9e8fb?w=800&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-27",
                enlace = "https://www.youtube.com/@UniversidadTecnicaEstataldeQuevedo",
                orden = 1
            ),
            VideoYoutube(
                id = 302L,
                titulo = "Recorrido por las obras de modernización del campus universitario y áreas deportivas",
                imagenUrl = "https://images.unsplash.com/photo-1574717024653-61fd2cf4d44d?w=800&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-20",
                enlace = "https://www.youtube.com/@UniversidadTecnicaEstataldeQuevedo",
                orden = 2
            ),
            VideoYoutube(
                id = 303L,
                titulo = "Ceremonia de Reconocimiento a la Excelencia Académica y Docente",
                imagenUrl = "https://images.unsplash.com/photo-1511578314322-379afb476865?w=800&auto=format&fit=crop&q=80",
                fechaPublicacion = "2026-11-13",
                enlace = "https://www.youtube.com/@UniversidadTecnicaEstataldeQuevedo",
                orden = 3
            )
        )
    }
}
