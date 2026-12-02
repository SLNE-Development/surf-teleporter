package dev.slne.surf.teleporter.core.client.dialog

import dev.slne.surf.teleporter.core.client.i18n.TeleporterTranslations
import net.kyori.adventure.text.Component

/**
 * The labels and tooltips of the buttons the teleporter dialogs offer, in the language of the player
 * the dialog is built for.
 *
 * @param language the language the texts are rendered in
 */
class TeleporterButtonTexts(private val language: String) {
    val createTeleporterLabel: Component get() = text("create.label")
    val createTeleporterTooltip: Component get() = text("create.tooltip")

    val showTeleportersLabel: Component get() = text("show-list.label")
    val showTeleportersTooltip: Component get() = text("show-list.tooltip")

    val closeLabel: Component get() = text("close.label")
    val cancelTooltip: Component get() = text("cancel.tooltip")

    val backLabel: Component get() = text("back.label")
    val backToMainTooltip: Component get() = text("back-to-main.tooltip")

    val createFromListLabel: Component get() = text("create.label")
    val createFromListTooltip: Component get() = text("create.tooltip")
    val createConfirmTooltip: Component get() = text("create-confirm.tooltip")

    val saveLabel: Component get() = text("save.label")
    val saveTooltip: Component get() = text("save.tooltip")

    val teleportLabel: Component get() = text("teleport.label")
    val teleportTooltip: Component get() = text("teleport.tooltip")

    val editLabel: Component get() = text("edit.label")
    val editTooltip: Component get() = text("edit.tooltip")

    val deleteLabel: Component get() = text("delete.label")
    val deleteTooltip: Component get() = text("delete.tooltip")

    val viewTeleporterLabel: Component get() = text("view.label")
    val viewTeleporterTooltip: Component get() = text("view.tooltip")

    val mainMenuTooltip: Component get() = text("main-menu.tooltip")
    val backToInfoTooltip: Component get() = text("back-to-info.tooltip")
    val backToListTooltip: Component get() = text("back-to-list.tooltip")

    private fun text(name: String) =
        TeleporterTranslations.translate(language, "${TeleporterTranslations.NAMESPACE}.button.$name")
}
