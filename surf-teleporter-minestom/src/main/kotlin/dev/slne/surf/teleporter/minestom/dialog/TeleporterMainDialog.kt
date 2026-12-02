package dev.slne.surf.teleporter.minestom.dialog

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.teleporter.core.client.dialog.TeleporterButtonTexts
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.teleporter.TeleporterService
import dev.slne.surf.teleporter.minestom.dialog.crud.TeleporterCreateDialog
import dev.slne.surf.teleporter.minestom.dialog.crud.view.TeleporterListDialog
import net.minestom.server.dialog.DialogActionButton

object TeleporterMainDialog {
    fun createDialog(language: String) = dialog {
        val texts = TeleporterDialogTexts(language)

        base {
            title(texts.dialogTitle)

            body {
                plainMessage(
                    texts.mainBody(TeleporterService.teleporterCount),
                    TeleporterDialogTexts.BODY_WIDTH
                )
            }
        }

        type {
            multiAction {
                action(createTeleporterButton(language, texts.buttons))
                action(showPadsButton(language, texts.buttons))
                exitAction(exitButton(texts.buttons))
            }
        }
    }

    private fun createTeleporterButton(
        language: String,
        buttons: TeleporterButtonTexts
    ): DialogActionButton = actionButton {
        label(buttons.createTeleporterLabel)
        tooltip(buttons.createTeleporterTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterCreateDialog.createDialog(language, it))
            }
        }
    }

    internal fun showPadsButton(
        language: String,
        buttons: TeleporterButtonTexts
    ): DialogActionButton = actionButton {
        label(buttons.showTeleportersLabel)
        tooltip(buttons.showTeleportersTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterListDialog.createDialog(language))
            }
        }
    }

    private fun exitButton(buttons: TeleporterButtonTexts): DialogActionButton = actionButton {
        label(buttons.closeLabel)
        tooltip(buttons.cancelTooltip)
        action {
            playerCallback {
                it.closeDialog()
            }
        }
    }
}
