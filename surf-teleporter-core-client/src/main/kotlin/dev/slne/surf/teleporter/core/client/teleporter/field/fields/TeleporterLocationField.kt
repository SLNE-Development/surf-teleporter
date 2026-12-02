package dev.slne.surf.teleporter.core.client.teleporter.field.fields

import dev.slne.surf.api.core.messages.Colors
import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import dev.slne.surf.teleporter.core.client.platform.TeleporterPlatform
import dev.slne.surf.teleporter.core.client.teleporter.TeleporterPosition
import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterField
import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterFieldParseResult
import dev.slne.surf.teleporter.core.client.teleporter.field.TeleporterInputs
import net.kyori.adventure.text.Component

class TeleporterLocationField(
    override val fieldName: String,
    override val displayNameKey: String,
    override val initialValue: TeleporterPosition
) : TeleporterField<TeleporterPosition> {

    @Volatile
    override var currentValue: TeleporterPosition = initialValue
        private set

    override fun parse(value: String): TeleporterFieldParseResult {
        val location = TeleporterInputs.parseLocation(value) ?: return WrongFormatResult(this)

        val worldKey = TeleporterPlatform.findWorldKey(location.worldName)
            ?: return WorldNotFoundResult(location.worldName)

        currentValue = TeleporterPosition(
            worldKey,
            location.x,
            location.y,
            location.z,
            location.yaw,
            location.pitch
        )

        return TeleporterFieldParseResult.Success(currentValue)
    }

    override fun asString(): String {
        val world = TeleporterPlatform.worldName(currentValue.worldKey)
            ?: currentValue.worldKey.value()
        val x = "%.2f".format(currentValue.x)
        val y = "%.2f".format(currentValue.y)
        val z = "%.2f".format(currentValue.z)
        val yaw = "%.2f".format(currentValue.yaw)
        val pitch = "%.2f".format(currentValue.pitch)

        return "$world, $x, $y, $z, $yaw, $pitch"
    }

    class WorldNotFoundResult(
        private val worldName: String
    ) : TeleporterFieldParseResult("teleporter.field.location.world-not-found") {
        override fun message(language: String): Component =
            TeleporterTranslations.translate(language, key!!, "world" to worldName)
    }

    class WrongFormatResult(
        private val field: TeleporterField<*>
    ) : TeleporterFieldParseResult("teleporter.field.location.wrong-format") {
        override fun message(language: String): Component =
            TeleporterTranslations.translate(
                language,
                key!!,
                "field" to field.displayName(language).colorIfAbsent(Colors.VARIABLE_VALUE)
            )
    }
}
