package com.example.khaperskiyteam.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

enum class UserRole {
    GUEST,
    ATHLETE,
    COACH,
    ADMIN
}

@Serializable
data class UserDto(

    val id: String,

    @SerialName("role_id")
    val roleId: Int,

    @SerialName("first_name")
    val firstName: String = "",

    @SerialName("last_name")
    val lastName: String = "",

    @SerialName("middle_name")
    val middleName: String? = null,

    @SerialName("birth_date")
    val birthDate: String? = null,

    val phone: String? = null,

    @SerialName("belt_id")
    val beltId: Int? = null,

    @SerialName("photo_url")
    val photoUrl: String? = null,

    @SerialName("public_profile")
    val publicProfile: Boolean = false,

    @SerialName("is_active")
    val isActive: Boolean = true,

    @SerialName("created_at")
    val createdAt: String? = null

) {
    val fullName: String
        get() = listOfNotNull(
            lastName,
            firstName,
            middleName
        ).filter {
            it.isNotBlank()
        }.joinToString(" ")
}