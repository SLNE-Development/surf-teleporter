@file:Suppress("UnstableApiUsage")

package dev.slne.surf.teleporter.dialogs.crud

import dev.slne.surf.teleporter.core.client.dialog.TeleporterActionType
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.dialogs.TeleporterDialog
import dev.slne.surf.teleporter.dialogs.crud.view.TeleporterInfoDialog
import io.papermc.paper.dialog.Dialog

object TeleporterEditDialog {
    fun createDialog(
        language: String,
        teleporter: Teleporter
    ): Dialog {
        val texts = TeleporterDialogTexts(language)

        return TeleporterDialog.create(
            language = language,
            teleporter = teleporter,
            dialogHeader = texts.editHeader
        ) {
            yes {
                label(texts.buttons.saveLabel)
                tooltip(texts.buttons.saveTooltip)
                action {
                    customPlayerClick { content, player ->
                        TeleporterDialog.handleConfirmation(
                            language = language,
                            player = player,
                            content = content,
                            actionType = TeleporterActionType.EDIT,
                            teleporter = teleporter
                        )
                    }
                }
            }

            no {
                label(texts.buttons.backLabel)
                tooltip(texts.buttons.cancelTooltip)
                action {
                    playerCallback {
                        it.showDialog(TeleporterInfoDialog.createDialog(language, teleporter))
                    }
                }
            }
        }
    }
}
