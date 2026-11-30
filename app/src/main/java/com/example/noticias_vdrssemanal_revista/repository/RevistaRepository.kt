
package com.example.noticias_vdrssemanal_revista.repository

import com.example.noticias_vdrssemanal_revista.data.SupabaseClient
import com.example.noticias_vdrssemanal_revista.model.Revista
import io.github.jan.supabase.postgrest.from

class RevistaRepository {

    suspend fun obtenerRevistas(): List<Revista> {

        val revistas = SupabaseClient.client
            .from("revistas")
            .select()
            .decodeList<Revista>()

        return revistas.sortedWith(
            compareByDescending<Revista> { it.anio }
                .thenByDescending { it.mes ?: 0 }
        )
    }
}
