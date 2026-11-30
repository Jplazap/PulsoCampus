package com.example.noticias_vdrssemanal_revista.repository

import com.example.noticias_vdrssemanal_revista.data.SupabaseClient
import com.example.noticias_vdrssemanal_revista.model.Noticia
import io.github.jan.supabase.postgrest.from

class NoticiaRepository {

    suspend fun obtenerNoticias(): List<Noticia> {

        val noticias = SupabaseClient.client
            .from("noticias")
            .select()
            .decodeList<Noticia>()

        return noticias.sortedByDescending {
            it.fechaPublicacion
        }
    }
}
