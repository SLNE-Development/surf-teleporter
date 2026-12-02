package dev.slne.surf.teleporter.core.client.teleporter.field

import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import net.kyori.adventure.text.Component

/**
 * The outcome of reading a value typed into a teleporter dialog.
 *
 * A failed outcome names the text ([key]) that tells the player what was wrong; it is rendered in
 * the player's language only when it is shown.
 *
 * @property key the full key of the text describing the outcome, `null` for a success
 */
abstract class TeleporterFieldParseResult(val key: String?) {

    /**
     * Renders the text describing this outcome.
     *
     * @param language the language to render in
     * @return the text, empty for a success
     */
    open fun message(language: String): Component =
        key?.let { TeleporterTranslations.translate(language, it) } ?: Component.empty()

    class Success<T>(val value: T) : TeleporterFieldParseResult(null)

    val isSuccess: Boolean get() = this is Success<*>
}
