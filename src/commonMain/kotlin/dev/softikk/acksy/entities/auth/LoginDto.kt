package dev.softikk.acksy.dev.softikk.acksy.entities.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class LoginReceiveDto(
    val email: String, @SerialName("temp_token") val tempToken: Uuid
)

@Serializable
data class LoginRespondDto(
    val access: String, val refresh: Uuid
)