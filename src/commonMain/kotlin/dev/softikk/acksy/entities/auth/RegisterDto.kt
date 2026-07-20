package dev.softikk.acksy.dev.softikk.acksy.entities.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class RegisterReceiveDto(
    val email: String, @SerialName("temp_token") val tempToken: Uuid, val username: String
)

@Serializable
data class RegisterRespondDto(
    val access: String, val refresh: Uuid
)