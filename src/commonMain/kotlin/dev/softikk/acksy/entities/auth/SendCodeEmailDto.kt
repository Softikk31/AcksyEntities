package dev.softikk.acksy.dev.softikk.acksy.entities.auth

import kotlinx.serialization.Serializable

@Serializable
data class SendCodeEmailReceiveDto(
    val email: String
)