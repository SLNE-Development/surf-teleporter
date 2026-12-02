@file:Suppress("UnstableApiUsage")

package dev.slne.surf.teleporter.dialogs.error

import dev.slne.surf.api.paper.dialog.base
import dev.slne.surf.api.paper.dialog.builder.actionButton
import dev.slne.surf.api.paper.dialog.dialog
import dev.slne.surf.api.paper.dialog.type
import dev.slne.surf.teleporter.core.client.dialog.TeleporterActionType
import dev.slne.surf.teleporter.core.client.dialog.TeleporterButtonTexts
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.dialogs.TeleporterMainDialog
import dev.slne.surf.teleporter.dialogs.crud.view.TeleporterInfoDialog
import dev.slne.surf.teleporter.dialogs.crud.view.TeleporterListDialog
import io.papermc.paper.registry.data.dialog.ActionButton

object TeleporterSuccessDialog {
    fun createDialog(
        language: String,
        type: TeleporterActionType,
        teleporter: Teleporter?
    ) = dialog {
        val texts = TeleporterDialogTexts(language)
        val buttons = texts.buttons

        base {
            title(texts.dialogTitle)

            body {
                plainMessage(
                    texts.successBody(type, teleporter),
                    TeleporterDialogTexts.BODY_WIDTH
                )
            }
        }

        type {
            when (type) {
                TeleporterActionType.CREATE -> {
                    confirmation(
                        viewTeleporterButton(language, buttons, teleporter!!),
                        mainMenuButton(language, buttons)
                    )
                }

                TeleporterActionType.EDIT -> {
                    notice(backToInfoButton(language, buttons, teleporter!!))
                }

                TeleporterActionType.DELETE -> {
                    notice(backToListButton(language, buttons))
                }
            }
        }
    }

    private fun viewTeleporterButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ): ActionButton = actionButton {
        label(buttons.viewTeleporterLabel)
        tooltip(buttons.viewTeleporterTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterInfoDialog.createDialog(language, teleporter))
            }
        }
    }

    private fun mainMenuButton(language: String, buttons: TeleporterButtonTexts): ActionButton =
        actionButton {
            label(buttons.backLabel)
            tooltip(buttons.mainMenuTooltip)
            action {
                playerCallback {
                    it.showDialog(TeleporterMainDialog.createDialog(language))
                }
            }
        }

    private fun backToInfoButton(
        language: String,
        buttons: TeleporterButtonTexts,
        teleporter: Teleporter
    ): ActionButton = actionButton {
        label(buttons.backLabel)
        tooltip(buttons.backToInfoTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterInfoDialog.createDialog(language, teleporter))
            }
        }
    }

    private fun backToListButton(language: String, buttons: TeleporterButtonTexts): ActionButton =
        actionButton {
            label(buttons.backLabel)
            tooltip(buttons.backToListTooltip)
            action {
                playerCallback {
                    it.showDialog(TeleporterListDialog.createDialog(language))
                }
            }
        }
}
