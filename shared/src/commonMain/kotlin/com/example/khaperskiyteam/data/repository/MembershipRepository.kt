package com.example.khaperskiyteam.data.repository

import com.example.khaperskiyteam.data.model.MembershipDto
import com.example.khaperskiyteam.data.supabase.SupabaseProvider
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order

class MembershipRepository {

    private val client = SupabaseProvider.client

    suspend fun getMemberships(): Result<List<MembershipDto>> =
        runCatching {
            client.from("memberships")
                .select {
                    filter {
                        eq("is_active", true)
                    }

                    order("sessions_count", Order.ASCENDING)
                }
                .decodeList<MembershipDto>()
        }
}