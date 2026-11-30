package com.example.noticias_vdrssemanal_revista.repository

import com.example.noticias_vdrssemanal_revista.data.SupabaseClient
import com.example.noticias_vdrssemanal_revista.model.VideoYoutube
import io.github.jan.supabase.postgrest.from

class VideoYoutubeRepository {

    suspend fun obtenerVideos(): List<VideoYoutube> {

        return SupabaseClient.client
            .from("videos_youtube")
            .select()
            .decodeList<VideoYoutube>()
            .sortedBy { it.orden }
    }
}
