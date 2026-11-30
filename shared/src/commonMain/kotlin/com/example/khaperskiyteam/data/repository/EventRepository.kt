package com.example.khaperskiyteam.data.repository

import com.example.khaperskiyteam.data.model.EventCategoryDto
import com.example.khaperskiyteam.data.model.EventDto
import com.example.khaperskiyteam.data.supabase.SupabaseProvider
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

class EventRepository {

    private val client = SupabaseProvider.client

    suspend fun getEvents(): Result<List<EventDto>> =
        runCatching {
            client.from("events")
                .select {
                    order("starts_at", Order.ASCENDING)
                }
                .decodeList<EventDto>()
        }

    suspend fun getCategories(): Result<List<EventCategoryDto>> =
        runCatching {
            client.from("event_categories")
                .select()
                .decodeList<EventCategoryDto>()
        }

    suspend fun getEventById(id: Long): Result<EventDto> =
        runCatching {
            client.from("events")
                .select {
                    filter {
                        eq("id", id)
                    }
                }
                .decodeSingle<EventDto>()
        }
}