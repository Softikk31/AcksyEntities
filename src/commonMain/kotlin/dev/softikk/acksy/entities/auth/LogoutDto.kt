package dev.softikk.acksy.dev.softikk.acksy.entities.auth

import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class LogoutReceiveDto(
    val refresh: Uuid
)