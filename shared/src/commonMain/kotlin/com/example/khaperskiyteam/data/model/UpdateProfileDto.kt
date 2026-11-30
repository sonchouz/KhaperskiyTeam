package com.example.khaperskiyteam.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UpdateProfileDto(

    @SerialName("first_name")
    val firstName: String,

    @SerialName("last_name")
    val lastName: String,

    @SerialName("middle_name")
    val middleName: String? = null,

    @SerialName("birth_date")
    val birthDate: String? = null,

    val phone: String? = null,

    @SerialName("public_profile")
    val publicProfile: Boolean = false
)