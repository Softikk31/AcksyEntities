package dev.softikk.acksy.dev.softikk.acksy.entities.auth

import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class RefreshReceiveDto(
    val refresh: Uuid
)

@Serializable
data class RefreshRespondDto(
    val access: String, val refresh: Uuid
)