package dev.slne.surf.teleporter.core.client.message

import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import net.kyori.adventure.dialog.DialogLike
import net.kyori.adventure.text.Component
import net.kyori.adventure.text.event.ClickEvent
import net.kyori.adventure.text.event.HoverEvent

/**
 * The chat messages teleporters send to players, in the language of the receiver.
 *
 * Dialogs are handed in as suppliers, so that a dialog only takes shape once a player actually asks
 * for it and therefore always shows the current state.
 */
object TeleporterMessages {
    /**
     * Tells a player that the block they looked at holds no teleporter and offers the list of all of
     * them.
     *
     * @param language the language of the player
     * @param listDialog the dialog listing every teleporter
     * @return the message to send
     */
    fun noTeleporterAtBlock(language: String, listDialog: () -> DialogLike): Component {
        val clickable = text(language, "here")
            .hoverEvent(HoverEvent.showText(text(language, "no-teleporter-hover")))
            .clickEvent(ClickEvent.callback { it.showDialog(listDialog()) })

        return text(language, "no-teleporter", "button" to clickable)
    }

    /**
     * Tells a player that the block they touched belongs to a teleporter and offers to show it.
     *
     * @param language the language of the player
     * @param infoDialog the dialog describing the teleporter
     * @return the message to send
     */
    fun teleporterAtBlock(language: String, infoDialog: () -> DialogLike): Component {
        val clickable = text(language, "here")
            .hoverEvent(HoverEvent.showText(text(language, "teleporter-here-hover")))
            .clickEvent(ClickEvent.callback { it.showDialog(infoDialog()) })

        return text(language, "teleporter-here", "button" to clickable)
    }

    /**
     * Tells a player that they were moved to a teleporter and offers to show it.
     *
     * @param language the language of the player
     * @param teleporterName the name of the teleporter the player was moved to
     * @param infoDialog the dialog describing the teleporter
     * @return the message to send
     */
    fun teleported(
        language: String,
        teleporterName: String,
        infoDialog: () -> DialogLike
    ): Component = text(language, "teleported", "name" to teleporterName)
        .hoverEvent(HoverEvent.showText(text(language, "teleported-hover")))
        .clickEvent(ClickEvent.callback { it.showDialog(infoDialog()) })

    /**
     * Reports how many teleporters were loaded after the configuration was read again.
     *
     * @param language the language of the receiver
     * @param teleporterCount how many teleporters were loaded
     * @return the message to send
     */
    fun reloaded(language: String, teleporterCount: Int): Component =
        text(language, "reloaded", "count" to teleporterCount)

    /**
     * Tells a player that something went wrong.
     *
     * @param language the language of the player
     * @return the message to send
     */
    fun genericError(language: String): Component = text(language, "generic-error")

    private fun text(language: String, name: String, vararg placeholders: Pair<String, Any?>) =
        TeleporterTranslations.translate(
            language,
            "${TeleporterTranslations.NAMESPACE}.message.$name",
            *placeholders
        )
}
