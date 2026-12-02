package dev.slne.surf.teleporter.minestom.dialog.crud

import dev.slne.surf.teleporter.core.client.dialog.TeleporterActionType
import dev.slne.surf.teleporter.core.client.dialog.TeleporterDialogTexts
import dev.slne.surf.teleporter.core.client.teleporter.Teleporter
import dev.slne.surf.teleporter.minestom.dialog.TeleporterDialog
import dev.slne.surf.teleporter.minestom.dialog.TeleporterMainDialog
import dev.slne.surf.teleporter.minestom.teleporter.toTeleporterPosition
import net.minestom.server.dialog.Dialog
import net.minestom.server.entity.Player
import java.util.*

object TeleporterCreateDialog {
    fun createDialog(
        language: String,
        player: Player,
        teleporter: Teleporter? = null
    ): Dialog {
        val texts = TeleporterDialogTexts(language)

        return TeleporterDialog.create(
            language = language,
            teleporter = teleporter ?: newTeleporter(player),
            dialogHeader = texts.createHeader
        ) { teleporter ->
            yes {
                label(texts.buttons.createTeleporterLabel)
                tooltip(texts.buttons.createConfirmTooltip)

                action {
                    customPlayerClick { content, player ->
                        TeleporterDialog.handleConfirmation(
                            language,
                            player,
                            content,
                            TeleporterActionType.CREATE,
                            teleporter
                        )
                    }
                }
            }

            no {
                label(texts.buttons.backLabel)
                tooltip(texts.buttons.cancelTooltip)
                action {
                    playerCallback {
                        it.showDialog(TeleporterMainDialog.createDialog(language))
                    }
                }
            }
        }
    }

    private fun newTeleporter(player: Player): Teleporter {
        val position = player.toTeleporterPosition()
            ?: error("Cannot create a teleporter in a world without an identity")

        return Teleporter(
            uuid = UUID.randomUUID(),
            name = player.username,
            originLocation = position,
            targetLocation = position,
            width = 3.0,
            length = 3.0,
            height = 3.0
        )
    }
}
