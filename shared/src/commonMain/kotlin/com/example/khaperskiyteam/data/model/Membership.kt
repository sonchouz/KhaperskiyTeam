package com.example.khaperskiyteam.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MembershipDto(

    val id: Long,

    val name: String,

    @SerialName("training_type")
    val trainingType: String,

    @SerialName("sessions_count")
    val sessionsCount: Int,

    val price: Double,

    @SerialName("validity_days")
    val validityDays: Int? = null,

    val description: String? = null,

    @SerialName("is_active")
    val isActive: Boolean = true
)