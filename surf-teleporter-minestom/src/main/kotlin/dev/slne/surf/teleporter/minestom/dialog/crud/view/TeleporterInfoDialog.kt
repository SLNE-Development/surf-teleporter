package dev.slne.surf.teleporter.minestom.dialog.crud.view

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.teleporter.core.client.dialog.TeleporterButtonTexts
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.message.TeleporterMessages
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.minestom.dialog.crud.TeleporterDeleteDialog
import dev.slne.surf.teleporter.minestom.dialog.crud.TeleporterEditDialog
import dev.slne.surf.teleporter.minestom.teleporter.moveTo
import net.minestom.server.dialog.Dialog

object TeleporterInfoDialog {
    fun createDialog(language: String, teleporter: Teleporter): Dialog = dialog {
        val texts = TeleporterDialogTexts(language)

        base {
            title(texts.infoTitle(teleporter))

            body {
                plainMessage(
                    texts.infoBody(teleporter),
                    TeleporterDialogTexts.BODY_WIDTH
                )
            }
        }
        type {
            multiAction {
                action(teleportButton(language, texts.buttons, teleporter))
                action(editButton(language, texts.buttons, teleporter))
                action(deleteButton(language, texts.buttons, teleporter))

                columns(TeleporterDialogTexts.INFO_COLUMNS)
                exitAction(backButton(language, texts.buttons))
            }
        }
    }

    private fun backButton(language: String, buttons: TeleporterButtonTexts) = actionButton {
        label(buttons.backLabel)
        tooltip(buttons.cancelTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterListDialog.createDialog(language))
            }
        }
    }

    private fun deleteButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ) = actionButton {
        label(buttons.deleteLabel)
        tooltip(buttons.deleteTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterDeleteDialog.createDialog(language, teleporter))
            }
        }
    }

    internal fun teleportButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ) = actionButton {
        label(buttons.teleportLabel)
        tooltip(buttons.teleportTooltip)
        action {
            playerCallback { player ->
                player.moveTo(teleporter.originLocation) ?: return@playerCallback

                player.sendMessage(
                    TeleporterMessages.teleported(language, teleporter.name) {
                        createDialog(language, teleporter)
                    }
                )
                player.closeDialog()
            }
        }
    }

    private fun editButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ) = actionButton {
        label(buttons.editLabel)
        tooltip(buttons.editTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterEditDialog.createDialog(language, teleporter))
            }
        }
    }
}
