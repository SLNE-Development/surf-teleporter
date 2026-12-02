package dev.slne.surf.teleporter.core.client.teleporter.field.fields

import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterField
import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterFieldParseResult

class TeleporterNameField(
    override val initialValue: String
) : TeleporterField<String> {
    override val fieldName: String = "teleporter_name"
    override val displayNameKey: String = "teleporter.field.name.label"

    @Volatile
    override var currentValue: String = initialValue
        private set

    override fun parse(value: String): TeleporterFieldParseResult {
        val value = value.trim()

        if (value.isBlank()) {
            return NameBlankResult
        }

        currentValue = value

        return TeleporterFieldParseResult.Success(value)
    }

    override fun asString(): String = currentValue

    object NameBlankResult : TeleporterFieldParseResult("teleporter.field.name.blank")
}
