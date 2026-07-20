package dev.softikk.acksy.dev.softikk.acksy.entities.auth

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class ConfirmCodeEmailReceiveDto(
    val email: String, val code: String
)

@Serializable
data class ConfirmCodeEmailRespondDto(
    @SerialName("temp_token") val tempToken: Uuid
)