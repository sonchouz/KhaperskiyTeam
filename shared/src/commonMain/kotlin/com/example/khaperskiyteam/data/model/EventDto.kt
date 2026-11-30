package com.example.khaperskiyteam.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class EventDto(
    val id: Long,

    @SerialName("category_id")
    val categoryId: Int,

    val title: String,

    @SerialName("starts_at")
    val startsAt: String,

    val location: String,

    val description: String? = null,

    @SerialName("image_url")
    val imageUrl: String? = null
)