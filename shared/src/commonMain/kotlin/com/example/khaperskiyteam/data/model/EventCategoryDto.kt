package com.example.khaperskiyteam.data.model

import kotlinx.serialization.Serializable


@Serializable
data class EventCategoryDto(
    val id: Int,
    val code: String,
    val name: String
)