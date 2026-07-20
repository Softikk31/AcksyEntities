package dev.softikk.acksy.dev.softikk.acksy.entities.settings

import kotlinx.serialization.Serializable

@Serializable
class GetSettingsRespondDto(
    val settings: dev.softikk.acksy.dev.softikk.acksy.models.SettingsAppModel
)