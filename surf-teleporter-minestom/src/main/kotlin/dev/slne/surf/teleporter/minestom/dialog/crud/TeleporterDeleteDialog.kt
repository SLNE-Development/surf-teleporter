package dev.slne.surf.teleporter.minestom.dialog.crud

import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.teleporter.core.client.dialog.TeleporterActionType
import dev.slne.surf.teleporter.core.client.dialog.TeleporterButtonTexts
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.core.client.teleporter.TeleporterService
import dev.slne.surf.teleporter.minestom.dialog.crud.view.TeleporterInfoDialog
import dev.slne.surf.teleporter.minestom.dialog.error.TeleporterSuccessDialog
import net.minestom.server.dialog.Dialog

object TeleporterDeleteDialog {
    fun createDialog(language: String, teleporter: Teleporter): Dialog = dialog {
        val texts = TeleporterDialogTexts(language)

        base {
            title(texts.dialogTitle)

            body {
                plainMessage(
                    texts.deleteBody(teleporter),
                    TeleporterDialogTexts.BODY_WIDTH
                )
            }
        }

        type {
            confirmation(
                confirmButton(language, texts.buttons, teleporter),
                backButton(language, texts.buttons, teleporter)
            )
        }
    }

    private fun backButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ) = actionButton {
        label(buttons.backLabel)
        tooltip(buttons.cancelTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterInfoDialog.createDialog(language, teleporter))
            }
        }
    }

    private fun confirmButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ) = actionButton {
        label(buttons.deleteLabel)
        tooltip(buttons.deleteTooltip)
        action {
            playerCallback {
                TeleporterService.unregisterTeleporter(teleporter)

                it.showDialog(
                    TeleporterSuccessDialog.createDialog(
                        language,
                        TeleporterActionType.DELETE,
                        null
                    )
                )
            }
        }
    }
}
