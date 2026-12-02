package dev.slne.surf.teleporter.core.client.teleporter.field

import dev.slne.surf.api.core.messages.Colors
import dev.slne.surf.api.core.messages.builder.SurfComponentBuilder
import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import net.kyori.adventure.text.Component

/**
 * A single configurable value of a teleporter, as it is shown and typed in the teleporter dialogs.
 *
 * @param T the kind of value this field holds
 */
interface TeleporterField<T> {
    /**
     * The key this field is declared under, and the key its value is reported back under.
     */
    val fieldName: String

    /**
     * The full key of the text naming this field for players.
     */
    val displayNameKey: String

    /**
     * The value this field started out with.
     */
    val initialValue: T

    /**
     * The value this field currently holds.
     */
    val currentValue: T

    /**
     * Renders the name this field is shown to players under.
     *
     * @param language the language to render in
     * @return the name
     */
    fun displayName(language: String): Component =
        TeleporterTranslations.translate(language, displayNameKey)

    /**
     * Appends this field's name and current value to [builder].
     *
     * @param builder the builder to append to
     * @param language the language to render the name in
     */
    fun appendInfo(builder: SurfComponentBuilder, language: String) = builder.append {
        append(displayName(language).colorIfAbsent(Colors.VARIABLE_KEY))
        variableKey(":")
        appendSpace()
        variableValue(asString())
    }

    /**
     * Reads [value] into this field, adopting it when it could be read.
     *
     * @param value the value typed by the player
     * @return the outcome of reading the value
     */
    fun parse(value: String): TeleporterFieldParseResult

    /**
     * Reads the value [values] holds for this field, adopting it when it could be read.
     *
     * @param values the values a dialog collected, by field name
     * @return the outcome of reading the value
     */
    fun parse(values: (String) -> String?) = parse(values(fieldName) ?: "")

    /**
     * Renders the current value the way it is shown and typed in the dialogs.
     *
     * @return the rendered value
     */
    fun asString(): String
}
