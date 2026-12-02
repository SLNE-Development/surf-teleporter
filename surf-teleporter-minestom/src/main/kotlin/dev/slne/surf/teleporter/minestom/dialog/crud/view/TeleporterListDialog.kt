package dev.slne.surf.teleporter.minestom.dialog.crud.view

import dev.slne.surf.api.core.util.toObjectSet
import dev.slne.surf.api.minestom.dialog.base
import dev.slne.surf.api.minestom.dialog.builder.actionButton
import dev.slne.surf.api.minestom.dialog.dialog
import dev.slne.surf.api.minestom.dialog.type
import dev.slne.surf.teleporter.core.client.dialog.TeleporterButtonTexts
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.core.client.teleporter.TeleporterService
import dev.slne.surf.teleporter.minestom.dialog.TeleporterMainDialog
import dev.slne.surf.teleporter.minestom.dialog.crud.TeleporterCreateDialog
import net.minestom.server.dialog.Dialog

object TeleporterListDialog {
    fun createDialog(language: String): Dialog {
        val texts = TeleporterDialogTexts(language)
        val teleporters = TeleporterService.teleporters

        val dialogList = buildPadDialogList(language, teleporters)

        if (dialogList.isEmpty()) {
            return dialog {
                base {
                    title(texts.dialogTitle)

                    body {
                        plainMessage(
                            texts.emptyListBody,
                            TeleporterDialogTexts.BODY_WIDTH
                        )
                    }
                }

                type {
                    confirmation(
                        createButton(language, texts.buttons),
                        backButton(language, texts.buttons)
                    )
                }
            }
        }

        return dialog {
            base {
                title(texts.dialogTitle)

                body {
                    plainMessage(
                        texts.listBody(teleporters.size),
                        TeleporterDialogTexts.BODY_WIDTH
                    )
                }
            }

            type {
                dialogList {
                    addAll(dialogList)
                    buttonWidth(TeleporterDialogTexts.LIST_BUTTON_WIDTH)
                    columns(TeleporterDialogTexts.LIST_COLUMNS)
                    exitAction(backButton(language, texts.buttons))
                }
            }
        }
    }

    private fun buildPadDialogList(language: String, teleporters: Collection<Teleporter>) =
        teleporters.map { TeleporterInfoDialog.createDialog(language, it) }.toObjectSet()

    private fun backButton(language: String, buttons: TeleporterButtonTexts) = actionButton {
        label(buttons.backLabel)
        tooltip(buttons.backToMainTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterMainDialog.createDialog(language))
            }
        }
    }

    private fun createButton(language: String, buttons: TeleporterButtonTexts) = actionButton {
        label(buttons.createFromListLabel)
        tooltip(buttons.createFromListTooltip)
        action {
            playerCallback {
                it.showDialog(TeleporterCreateDialog.createDialog(language, it))
            }
        }
    }
}
